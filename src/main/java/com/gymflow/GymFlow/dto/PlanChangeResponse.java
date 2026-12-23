package com.gymflow.GymFlow.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class PlanChangeResponse {
	private Long subscriptionId;
	private String changeType;
	private String oldPlanName;
	private BigDecimal oldPlanPrice;
	private String newPlanName;
	private BigDecimal newPlanPrice;
	private BigDecimal priceDifference;
	private BigDecimal proratedAmount;
	private BigDecimal amountToPay;
	private BigDecimal memberCredit;
	private String message;
	
}
