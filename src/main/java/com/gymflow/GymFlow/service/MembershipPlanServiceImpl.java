package com.gymflow.GymFlow.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gymflow.GymFlow.dto.MembershipPlanRequest;
import com.gymflow.GymFlow.dto.MembershipPlanResponse;
import com.gymflow.GymFlow.entity.MembershipPlan;
import com.gymflow.GymFlow.exception.MembershipPlanNotFoundException;
import com.gymflow.GymFlow.repository.MembershipPlanRepository;

@Service
public class MembershipPlanServiceImpl implements MembershipPlanService{
	@Autowired
	private MembershipPlanRepository membershipPlanRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	public MembershipPlanResponse createPlan(MembershipPlanRequest request) {
		
		MembershipPlan plan = new MembershipPlan();
		plan.setPlanName(request.getPlanName());
		plan.setDescription(request.getDescription());
		plan.setDurationInDays(request.getDurationInDays());
		plan.setPrice(request.getPrice());
		plan.setActive(request.getActive()!=null ? request.getActive():true);
		
		MembershipPlan savedPlan=membershipPlanRepository.save(plan);
		
		MembershipPlanResponse response = new MembershipPlanResponse();
		response.setId(savedPlan.getId());
		response.setPlanName(savedPlan.getPlanName());
		response.setDescription(savedPlan.getDescription());
		response.setDurationInDays(savedPlan.getDurationInDays());
		response.setPrice(savedPlan.getPrice());
		response.setActive(savedPlan.getActive());
		return response;
	}

	public List<MembershipPlanResponse> getAllPlans(){
		List<MembershipPlan> plans = membershipPlanRepository.findAll();
		return plans.stream().map(plan-> new MembershipPlanResponse(
				plan.getId(),
				plan.getPlanName(),
				plan.getDescription(),
				plan.getDurationInDays(),
				plan.getPrice(),
				plan.getActive()
				)).toList();
	}
	public MembershipPlanResponse getPlanById(Long id) {
		MembershipPlan plan = membershipPlanRepository.findById(id).orElseThrow(()->
		new MembershipPlanNotFoundException("Membership plan not found with id :"+id));
		
		MembershipPlanResponse response = new MembershipPlanResponse();
		response.setId(plan.getId());
	    response.setPlanName(plan.getPlanName());
	    response.setDescription(plan.getDescription());
	    response.setDurationInDays(plan.getDurationInDays());
	    response.setPrice(plan.getPrice());
	    response.setActive(plan.getActive());

	    return response;
	}
	
	public MembershipPlanResponse updatePlanById(long id, MembershipPlanRequest request) {
		MembershipPlan plan = membershipPlanRepository.findById(id).orElseThrow(()->
		new  MembershipPlanNotFoundException("Membership plan not found with id :"+id));
	    plan.setPlanName(request.getPlanName());
	    plan.setDescription(request.getDescription());
	    plan.setDurationInDays(request.getDurationInDays());
	    plan.setPrice(request.getPrice());

	    if (request.getActive() != null) {
	        plan.setActive(request.getActive());
	    }
	    MembershipPlan updatedPlan = membershipPlanRepository.save(plan);
	    
	    return modelMapper.map(updatedPlan, MembershipPlanResponse.class);
	    
	}
	
	public void deleteById(Long id) {
		MembershipPlan plan = membershipPlanRepository.findById(id).orElseThrow(()->
		new  MembershipPlanNotFoundException("Membership plan not found with id :"+id));
		membershipPlanRepository.delete(plan);
	}

	
}
