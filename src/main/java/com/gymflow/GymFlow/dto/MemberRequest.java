package com.gymflow.GymFlow.dto;

import java.time.LocalDate;

import com.gymflow.GymFlow.enums.MemberStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MemberRequest {
	private Long userId;
	private LocalDate dateOfBirth;
	private String gender;
	private String address;

	private MemberStatus status;
}
