package com.gymflow.GymFlow.service;

import java.time.LocalDate;
import java.util.List;

import com.gymflow.GymFlow.dto.AttendanceCorrectionRequest;
import com.gymflow.GymFlow.dto.AttendanceRequest;
import com.gymflow.GymFlow.dto.AttendanceResponse;
import com.gymflow.GymFlow.dto.MonthlyAttendanceResponse;

public interface AttendanceService {
	
	AttendanceResponse checkIn(AttendanceRequest request);
	AttendanceResponse checkOut(Long memberId);
	List<AttendanceResponse> getAllAttendance();
	List<AttendanceResponse>  getAttendanceByMemberId(Long memberId);
	List<AttendanceResponse> getTodayAttendance();
	long getCurrentlyPresentCount();
	List<AttendanceResponse> getAttendanceByDate(LocalDate date);
	List<AttendanceResponse> getAttendanceBetweenDates(LocalDate startDate , LocalDate endDate);
	long getTotalAttendanceDays(Long memberId);
	List<AttendanceResponse> getMontlyAttendance(Long memberId, int month , int year);
	MonthlyAttendanceResponse getMonthyAttendanceSummary(Long memberId, int month , int year);
	AttendanceResponse correctAttendance(Long attendanceId, AttendanceCorrectionRequest request);
}

