package com.gymflow.GymFlow.service;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.YearMonth;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gymflow.GymFlow.dto.AttendanceCorrectionRequest;
import com.gymflow.GymFlow.dto.AttendanceRequest;
import com.gymflow.GymFlow.dto.AttendanceResponse;
import com.gymflow.GymFlow.dto.MonthlyAttendanceResponse;
import com.gymflow.GymFlow.entity.Attendance;
import com.gymflow.GymFlow.entity.Member;
import com.gymflow.GymFlow.entity.MemberSubscription;
import com.gymflow.GymFlow.enums.SubscriptionStatus;
import com.gymflow.GymFlow.exception.InactiveMembershipPlanException;
import com.gymflow.GymFlow.exception.MemberNotFoundException;
import com.gymflow.GymFlow.repository.AttendanceRepository;
import com.gymflow.GymFlow.repository.MemberRepository;
import com.gymflow.GymFlow.repository.MemberSubscriptionRepository;


@Service
public class AttendanceServiceImpl implements AttendanceService{

	@Autowired
	private AttendanceRepository attendanceRepository;
	
	@Autowired
	private MemberRepository memberRepository;
	
	@Autowired
	private MemberSubscriptionRepository subscriptionRepository;
	
	private AttendanceResponse maptoResponse(Attendance attendance) {
		return new AttendanceResponse(attendance.getId(),
				attendance.getMember().getId(),
				attendance.getMember().getUser().getName(), 
				attendance.getAttendanceDate(), 
				attendance.getCheckInTime(), 
				attendance.getCheckOutTime());
	}
	
	@Transactional
	public AttendanceResponse checkIn(AttendanceRequest request) {
		Member member = memberRepository.findById(request.getMemberId()).
				orElseThrow(()-> new MemberNotFoundException("Member not found with id :"+request.getMemberId()));
		MemberSubscription subscription = subscriptionRepository.
				findByMember_IdAndStatus(member.getId(), SubscriptionStatus.Active).
				orElseThrow(()->new InactiveMembershipPlanException("No active subscription found for member : "+member.getId()));
			
		LocalDate today = LocalDate.now();
		
		if (today.isBefore(subscription.getStartDate()) ||
		        today.isAfter(subscription.getEndDate())) {
		    throw new IllegalArgumentException(
		            "Subscription is not valid today");
		}

		if (subscription.getFreezeStartDate() != null &&
		        subscription.getFreezeEndDate() != null &&
		        !today.isBefore(subscription.getFreezeStartDate()) &&
		        !today.isAfter(subscription.getFreezeEndDate())) {
		    throw new IllegalArgumentException(
		            "Subscription is currently frozen");
		}
		if(attendanceRepository.findByMemberIdAndAttendanceDate(member.getId(), today).isPresent()) {
			throw new IllegalArgumentException("Member already checkedIn today");
		}
		Attendance attendance = new Attendance();
		attendance.setMember(member);
		attendance.setAttendanceDate(today);
		attendance.setCheckInTime(LocalTime.now());
		
		Attendance saved = attendanceRepository.save(attendance);
		return maptoResponse(saved);
	}

	
	@Transactional
	public AttendanceResponse checkOut(Long memberId) {
		Attendance attendance = attendanceRepository.findByMemberIdAndAttendanceDate(memberId, LocalDate.now()).
				orElseThrow(()-> new IllegalArgumentException("No check-in found for today"));
		if(attendance.getCheckOutTime()!=null) {
			throw new IllegalArgumentException("Member already check-out today");
		}
		attendance.setCheckOutTime(LocalTime.now());
		Attendance saved = attendanceRepository.save(attendance);
		return maptoResponse(saved);
	}
	
	@Transactional(readOnly = true)
	public List<AttendanceResponse> getAllAttendance(){
		return attendanceRepository.findAll().stream().map(this::maptoResponse).toList();
	}

	@Transactional(readOnly = true)
	public List<AttendanceResponse> getAttendanceByMemberId(Long memberId){
		memberRepository.findById(memberId).
		orElseThrow(()->  new MemberNotFoundException("Member not found with id :"+memberId));
		return attendanceRepository.findByMemberId(memberId).stream().map(this::maptoResponse).toList();
	}
	
	@Transactional(readOnly = true)
	public List<AttendanceResponse> getTodayAttendance(){
		return attendanceRepository.findByAttendanceDate(LocalDate.now()).stream().map(this::maptoResponse).toList();
	}
	
	@Transactional(readOnly = true)
	public long getCurrentlyPresentCount() {
		return attendanceRepository.countByAttendanceDateAndCheckOutTimeIsNull(LocalDate.now());
	}
	
	@Transactional(readOnly = true)
	public List<AttendanceResponse> getAttendanceByDate(LocalDate date){
		return attendanceRepository.findByAttendanceDate(date).stream().map(this::maptoResponse).toList();
	}
	@Transactional(readOnly = true)
	public List<AttendanceResponse> getAttendanceBetweenDates(LocalDate startDate , LocalDate endDate){
	    if (startDate.isAfter(endDate)) {
	        throw new IllegalArgumentException(
	                "Start date must not be after end date");
	    }
		return attendanceRepository.findByAttendanceDateBetween(startDate, endDate).stream().map(this::maptoResponse).toList();
	}
	
	@Transactional(readOnly = true)
	public long getTotalAttendanceDays(Long memberId){
		memberRepository.findById(memberId).orElseThrow(()-> new MemberNotFoundException("Member not found with id :"+memberId));
		return attendanceRepository.countByMember_Id(memberId);
	}
	
	@Transactional(readOnly = true)
	public List<AttendanceResponse> getMontlyAttendance(Long memberId, int month, int year){
		memberRepository.findById(memberId).
		orElseThrow(()-> new MemberNotFoundException("Member not found with id :"+memberId));
		YearMonth yearMonth = YearMonth.of(year, month);
		return attendanceRepository.findByMember_IdAndAttendanceDateBetween(memberId,
				yearMonth.atDay(1), 
				yearMonth.atEndOfMonth()).stream().map(this::maptoResponse).toList();
	}
	
	@Transactional(readOnly = true)
	public MonthlyAttendanceResponse getMonthyAttendanceSummary(Long memberId, int month , int year) {
		Member member= memberRepository.findById(memberId).
		orElseThrow(()-> new MemberNotFoundException("Member not found with id :"+memberId));
		YearMonth yearMonth;

	    try {
	        yearMonth = YearMonth.of(year, month);
	    } catch (DateTimeException e) {
	        throw new IllegalArgumentException("Invalid month or year");
	    }

	    LocalDate startDate =yearMonth.atDay(1);
	    LocalDate endDate = yearMonth.atEndOfMonth();
	    
	    List<Attendance> attendanceList= attendanceRepository.findByMember_IdAndAttendanceDateBetween(memberId, startDate, endDate);
	    long totalAttendanceDays=attendanceList.size();
	    int totalDaysInMonth= yearMonth.lengthOfMonth();
	    
	    double attendancePercentage=totalAttendanceDays==0 ? 0.0 : (totalAttendanceDays*100)/totalDaysInMonth;
	    return new MonthlyAttendanceResponse(
	            member.getId(),
	            member.getUser().getName(),
	            month,
	            year,
	            totalAttendanceDays,
	            totalDaysInMonth,
	            Math.round(attendancePercentage * 100.0) / 100.0
	    );
	}

	public AttendanceResponse correctAttendance(Long attendanceId ,AttendanceCorrectionRequest request ){
		Attendance attendance = attendanceRepository.findById(attendanceId).
				orElseThrow(()-> new IllegalArgumentException("Attendance not found with id : "+attendanceId));
		 if (request.getCheckInTime() == null) {
		        throw new IllegalArgumentException(
		                "Check-in time is required");
		    }

		    if (request.getCheckOutTime() != null &&
		            !request.getCheckOutTime().isAfter(request.getCheckInTime())) {

		        throw new IllegalArgumentException(
		                "Check-out time must be after check-in time");
		    }
		    attendance.setCheckInTime(request.getCheckInTime());
		    attendance.setCheckOutTime(request.getCheckOutTime());
		    
		    Attendance updated = attendanceRepository.save(attendance);
		    return maptoResponse(updated);
	}
}

