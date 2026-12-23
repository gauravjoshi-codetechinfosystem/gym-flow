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

import com.gymflow.GymFlow.dto.MemberRequest;
import com.gymflow.GymFlow.dto.MemberResponse;
import com.gymflow.GymFlow.service.MemberService;

@RestController
@RequestMapping("/api/members")
public class MemberController {
	
	@Autowired
	private MemberService memberService;
	
	@PostMapping
	public ResponseEntity<MemberResponse> registerMember(@RequestBody MemberRequest request) {
		MemberResponse response = memberService.registerMember(request);
		return  ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<MemberResponse> getMemberById(@PathVariable Long id){
		MemberResponse response = memberService.getMemberById(id);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping
	public ResponseEntity<List<MemberResponse>>getAllMembers(){
		List<MemberResponse> members= memberService.getAllMembers();
		return ResponseEntity.ok(members);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<MemberResponse> updateMembers(@PathVariable Long id,@RequestBody MemberRequest request){
		MemberResponse response = memberService.updateMember(id,request);
		return ResponseEntity.ok(response);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteMember(@PathVariable Long id ){
		memberService.deleteById(id);
		return  ResponseEntity.ok("Member deleted with id :"+id);
	}

}
