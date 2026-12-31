package com.gymflow.GymFlow.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.StreamingHttpOutputMessage.Body;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.gymflow.GymFlow.dto.MemberResponse;
import com.gymflow.GymFlow.dto.PlanChangeResponse;
import com.gymflow.GymFlow.dto.SubscriptionRequest;
import com.gymflow.GymFlow.dto.SubscriptionResponse;
import com.gymflow.GymFlow.entity.MemberSubscription;
import com.gymflow.GymFlow.enums.SubscriptionStatus;
import com.gymflow.GymFlow.service.MemberSubscriptionService;

import lombok.extern.java.Log;

@RestController
@RequestMapping("api/subscription")
public class MemberSubscriptionController {

	@Autowired
	private MemberSubscriptionService service;
	private
	
	@PostMapping
	public ResponseEntity<SubscriptionResponse> createSubscription(@RequestBody SubscriptionRequest request){
		SubscriptionResponse response = service.createSubscription(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
		
	@GetMapping
	public ResponseEntity<List<SubscriptionResponse>> getAllSubscription(){
		List<SubscriptionResponse> response = service.getAllSubscription();
		return ResponseEntity.ok(response);
	}
	@GetMapping("/{id}")
	public ResponseEntity<SubscriptionResponse> getSubscriptionbyId(@PathVariable Long id){
		SubscriptionResponse response = service.getSubscriptionById(id);
		return ResponseEntity.ok(response);
	}
	@PutMapping("/{id}")
	public ResponseEntity<SubscriptionResponse> updateSubscription(
			@PathVariable Long id,
			@RequestBody SubscriptionRequest request){
		SubscriptionResponse response = service.updateSubscriptionById(id, request);
		return ResponseEntity.ok(response);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteSubscription(@PathVariable Long id){
		service.deleteSubscription(id);
		return ResponseEntity.ok("Subscription deleted sucessfully with id :"+id);
	}
	
	@PutMapping("/{id}/cancel")
	public ResponseEntity<SubscriptionResponse> cancelSubscription(@PathVariable Long id){
		return ResponseEntity.ok(service.cancelSubscription(id));
	}
	
	@PostMapping("/{id}/renew")
	public ResponseEntity<SubscriptionResponse> renewSubscription(@PathVariable Long id){
		SubscriptionResponse response = service.renewSubscription(id);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping("/member/{memberId}")
	public ResponseEntity<List<SubscriptionResponse>> getSubscriptionsByMemberId(@PathVariable Long memberId){
		List<SubscriptionResponse> response = service.getSubscriptionByMemberId(memberId);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/member/{memberId}/active")
	public ResponseEntity<SubscriptionResponse> getActiveSubscriptionByMemberId(@PathVariable Long memberId){
		SubscriptionResponse response = service.getActiveSubscriptionByMemberId(memberId);
		return ResponseEntity.ok(response);
	}
	@GetMapping("/status/{status}")
	public ResponseEntity<List<SubscriptionResponse>> getSubscriptionByStatus(@PathVariable SubscriptionStatus status){
		List<SubscriptionResponse> response = service.getSubscriptionByStatus(status);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/{id}/remaining-days")
	public ResponseEntity<Long> getRemainingDays(@PathVariable Long id){
		return ResponseEntity.ok(service.getRemainingDays(id));
	}
	@PutMapping("/{id}/freeze")
	public ResponseEntity<SubscriptionResponse> freezeSubscription(@PathVariable Long id, @RequestParam int days){
		SubscriptionResponse response = service.freezeSubscription(id, days);
		return ResponseEntity.ok(response);
	}
	
	@PutMapping("/{subscriptionId}/change-plan")
	public ResponseEntity<PlanChangeResponse> changePlan(@PathVariable Long subscriptionId,@RequestParam Long newPlanId){
		PlanChangeResponse response = service.changeMembershipPlan(subscriptionId, newPlanId);
		return ResponseEntity.ok(response);
	}
	@GetMapping("/{id}/change-plan/preview")
	public ResponseEntity<PlanChangeResponse> previewPlanChange(
	        @PathVariable Long id,
	        @RequestParam Long newPlanId) {

	    return ResponseEntity.ok(
	        service.calculatePlanChange(id, newPlanId)
	    );
	}
}
