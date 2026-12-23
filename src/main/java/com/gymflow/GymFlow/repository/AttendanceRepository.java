package com.gymflow.GymFlow.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gymflow.GymFlow.entity.Attendance;


public interface AttendanceRepository  extends JpaRepository<Attendance, Long> {

	Optional<Attendance> findByMemberIdAndAttendanceDate(Long memberId, LocalDate attendanceDate);
	List<Attendance> findByMemberId(Long memberId);
	List<Attendance> findByAttendanceDate(LocalDate attendanceDate);
	long countByAttendanceDateAndCheckOutTimeIsNull(LocalDate attendanceDate);
	List<Attendance> findByAttendanceDateBetween(LocalDate startDate , LocalDate endDate);
	long countByMember_Id(long memberId);
	List<Attendance> findByMember_IdAndAttendanceDateBetween(Long memberId, LocalDate startDate , LocalDate endDate);
}
