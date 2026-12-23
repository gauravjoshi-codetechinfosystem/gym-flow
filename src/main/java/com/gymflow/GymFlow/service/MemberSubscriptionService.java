package com.gymflow.GymFlow.service;

import java.util.List;

import com.gymflow.GymFlow.dto.PlanChangeResponse;
import com.gymflow.GymFlow.dto.SubscriptionRequest;
import com.gymflow.GymFlow.dto.SubscriptionResponse;
import com.gymflow.GymFlow.enums.SubscriptionStatus;


public interface MemberSubscriptionService {

	SubscriptionResponse createSubscription(SubscriptionRequest request);
	List<SubscriptionResponse> getAllSubscription();
	SubscriptionResponse getSubscriptionById(Long id);
	SubscriptionResponse updateSubscriptionById(Long id , SubscriptionRequest request);
	void deleteSubscription(Long id);
	SubscriptionResponse cancelSubscription(Long id);
	void expireSubscriptions();
	
	SubscriptionResponse renewSubscription(Long id);
	
	List<SubscriptionResponse> getSubscriptionByMemberId(Long memberId);
	SubscriptionResponse getActiveSubscriptionByMemberId(Long memberId);
	List<SubscriptionResponse> getSubscriptionByStatus(SubscriptionStatus status);
	
	long getRemainingDays(Long id);
	
	SubscriptionResponse freezeSubscription(Long id , int freezeDays) ;
	
	void resumeFrozenSubscriptions();
	PlanChangeResponse changeMembershipPlan(Long subscriptionId, Long newPlanId);
	PlanChangeResponse calculatePlanChange(Long subscriptionId, Long newPlanId);
}


