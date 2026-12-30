package com.gymflow.GymFlow.dto;

import java.time.LocalTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AttendanceCorrectionRequest {

	private LocalTime checkInTime;
	private LocalTime checkOutTime;
}
