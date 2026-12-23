package com.gymflow.GymFlow.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.gymflow.GymFlow.enums.SubscriptionStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class SubscriptionResponse {

	private Long id;

	private Long memberId;
	private String memberName;

	private Long planId;
	private String planName;

	private BigDecimal price;
	private LocalDate startDate;
	private LocalDate endDate;
	private LocalDate freezeStartDate;
	private LocalDate freezeEndDate;
	private SubscriptionStatus status;

}
