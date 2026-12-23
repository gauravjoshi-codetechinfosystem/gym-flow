package com.gymflow.GymFlow.dto;

import java.math.BigDecimal;

import com.gymflow.GymFlow.enums.PaymentMethod;
import com.gymflow.GymFlow.enums.PaymentPurpose;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequest {

	private Long memberId;
	private Long planId;
	private Long subscriptionId;
	private Long newPlanId;
	private BigDecimal amount;
	private PaymentMethod paymentMethod;		
	private PaymentPurpose paymentPurpose;
	
}
