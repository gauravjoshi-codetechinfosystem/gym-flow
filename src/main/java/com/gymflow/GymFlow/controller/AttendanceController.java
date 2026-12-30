package com.gymflow.GymFlow.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gymflow.GymFlow.dto.AttendanceCorrectionRequest;
import com.gymflow.GymFlow.dto.AttendanceRequest;
import com.gymflow.GymFlow.dto.AttendanceResponse;
import com.gymflow.GymFlow.dto.MonthlyAttendanceResponse;
import com.gymflow.GymFlow.service.AttendanceService;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

	@Autowired
	private AttendanceService attendanceService;
	
	@PostMapping("/check-in")
	public ResponseEntity<AttendanceResponse> checkIn(@RequestBody AttendanceRequest request){
		return ResponseEntity.ok(attendanceService.checkIn(request));
	}
	@PutMapping("/check-out/{memberId}")
	public ResponseEntity<AttendanceResponse> checkOut(@PathVariable Long memberId){
		return ResponseEntity.ok(attendanceService.checkOut(memberId));
	}
	@GetMapping
	public ResponseEntity<List<AttendanceResponse>> getAllAttendance(){
		return ResponseEntity.ok(attendanceService.getAllAttendance());
	}
	@GetMapping("/member/{memberId}")
	public ResponseEntity<List<AttendanceResponse>> getAttendanceByMemberId(@PathVariable Long memberId){
		return ResponseEntity.ok(attendanceService.getAttendanceByMemberId(memberId));
	}
		
	@GetMapping("/today")
	public ResponseEntity<List<AttendanceResponse>> getTodayAttendance(){
		return ResponseEntity.ok(attendanceService.getTodayAttendance());
	}
	
	@GetMapping("/present-count")
	public ResponseEntity<Long> getCurrentlyPresentCount(){
		return ResponseEntity.ok(attendanceService.getCurrentlyPresentCount());
	}
	@GetMapping("/date")
	public ResponseEntity<List<AttendanceResponse>> getAttendanceByDate(@RequestParam LocalDate date){
			return ResponseEntity.ok(attendanceService.getAttendanceByDate(date));
	}
	@GetMapping("/history")
	public ResponseEntity<List<AttendanceResponse>> getAttendanceBetweenDates(@RequestParam LocalDate startDate, 
			@RequestParam LocalDate endDate){
		return ResponseEntity.ok(attendanceService.getAttendanceBetweenDates(startDate, endDate));
	}
	
	@GetMapping("/total-days/{memberId}")
	public ResponseEntity<Long> getTotalAttendanceDays(@PathVariable Long memberId){
		return ResponseEntity.ok(attendanceService.getTotalAttendanceDays(memberId));
	}
	@GetMapping("/monthly/{memberId}")
	public ResponseEntity<List<AttendanceResponse>> getMonthlyAttendance(@PathVariable Long memberId, 
			@RequestParam int month,
			@RequestParam int year){
		return ResponseEntity.ok(attendanceService.getMontlyAttendance(memberId, month, year));
	}	
	
	@GetMapping("/monthly-summary/{memberId}")
	public ResponseEntity<MonthlyAttendanceResponse> getMonthlySummary(
			@PathVariable Long  memberId, 
			@RequestParam int month ,
			@RequestParam int year ){
		
		return ResponseEntity.ok(attendanceService.getMonthyAttendanceSummary(memberId, month, year));
	}
	
	@PutMapping("/correct/{attendanceId}")
	public ResponseEntity<AttendanceResponse> getCorrectionAttendance(@PathVariable Long attendanceId,@RequestBody	AttendanceCorrectionRequest request){
		return ResponseEntity.ok(attendanceService.correctAttendance(attendanceId, request));
	}
}
