package com.gymflow.GymFlow.service;

import java.util.List;

import com.gymflow.GymFlow.dto.MemberRequest;
import com.gymflow.GymFlow.dto.MemberResponse;


public interface MemberService {

	MemberResponse registerMember(MemberRequest memberRequest);
	MemberResponse getMemberById(Long id);
	List<MemberResponse> getAllMembers();
	MemberResponse updateMember(Long id , MemberRequest request);
	void deleteById(Long id);
}
