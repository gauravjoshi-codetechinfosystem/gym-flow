package com.gymflow.GymFlow.dto;

import java.time.LocalDate;

import com.gymflow.GymFlow.enums.SubscriptionStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SubscriptionRequest {

	private Long memberId;
	private Long planId;
	private LocalDate startDate;
	private SubscriptionStatus subscriptionStatus;
}
