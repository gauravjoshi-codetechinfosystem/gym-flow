package com.gymflow.GymFlow.service;

import java.util.List;

import com.gymflow.GymFlow.dto.MembershipPlanRequest;
import com.gymflow.GymFlow.dto.MembershipPlanResponse;

public interface MembershipPlanService {

	MembershipPlanResponse createPlan(MembershipPlanRequest request);
	List<MembershipPlanResponse> getAllPlans();
	MembershipPlanResponse getPlanById(Long id );
	MembershipPlanResponse updatePlanById(long id, MembershipPlanRequest request);
	void deleteById(Long id);
	
}
	