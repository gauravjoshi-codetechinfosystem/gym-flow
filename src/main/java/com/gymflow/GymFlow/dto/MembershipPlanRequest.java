package com.gymflow.GymFlow.dto;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MembershipPlanRequest {

	private String planName;
	private String description;
	private Integer durationInDays;
	private BigDecimal price;
	private Boolean active;
}
