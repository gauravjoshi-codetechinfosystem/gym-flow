package com.gymflow.GymFlow.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class MonthlyAttendanceResponse {

	private Long memberId;
	private String memberName;
	private int month;
	private int year;
	private Long totalAttendanceDays;
	private int totalDaysInMonth;
	private double attendancePercentage;
}

