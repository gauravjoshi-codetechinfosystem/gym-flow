package com.gymflow.GymFlow.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MembershipPlanResponse {

	private Long id ;
	private String planName;
	private String description;
	private Integer durationInDays;
	private BigDecimal price;
	private Boolean active;
}
