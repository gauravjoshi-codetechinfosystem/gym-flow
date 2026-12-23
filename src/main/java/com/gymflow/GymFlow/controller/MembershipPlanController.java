package com.gymflow.GymFlow.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.gymflow.GymFlow.dto.MembershipPlanRequest;
import com.gymflow.GymFlow.dto.MembershipPlanResponse;
import com.gymflow.GymFlow.service.MembershipPlanService;

@RestController
@RequestMapping("/api/plans")
public class MembershipPlanController {
	
	@Autowired
	private MembershipPlanService service;
	
	@PostMapping
	public ResponseEntity<MembershipPlanResponse> createPlan(@RequestBody MembershipPlanRequest request){
		MembershipPlanResponse response =  service.createPlan(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping
	public ResponseEntity<List<MembershipPlanResponse>> getAllPlans(){
		List<MembershipPlanResponse> response = service.getAllPlans();
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<MembershipPlanResponse> getPlanById(@PathVariable Long id){
		MembershipPlanResponse response = service.getPlanById(id);
		return ResponseEntity.ok(response);
	}

	@PutMapping("/{id}")
	public ResponseEntity<MembershipPlanResponse> updatePlanById(@PathVariable Long id, @RequestBody MembershipPlanRequest request){
		MembershipPlanResponse response = service.updatePlanById(id, request);
		return ResponseEntity.ok(response);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteById(@PathVariable Long id){
		service.deleteById(id);
		return ResponseEntity.ok("Member deleted with id :"+id);
	}
}
