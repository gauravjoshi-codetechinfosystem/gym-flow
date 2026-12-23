package com.gymflow.GymFlow.dto;

import java.time.LocalDate;

import com.gymflow.GymFlow.enums.MemberStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MemberResponse {

	private Long id;
	private Long userId;
	private String name;
	private String email;
	private String phone;
	private LocalDate dateOfBirth;
	private String gender;
	private String address;
	private LocalDate joiningDate;
	private MemberStatus status;

}
