package com.gymflow.GymFlow.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gymflow.GymFlow.dto.MemberRequest;
import com.gymflow.GymFlow.dto.MemberResponse;
import com.gymflow.GymFlow.entity.Member;
import com.gymflow.GymFlow.entity.User;
import com.gymflow.GymFlow.enums.MemberStatus;
import com.gymflow.GymFlow.exception.MemberNotFoundException;
import com.gymflow.GymFlow.exception.UserNotFoundException;
import com.gymflow.GymFlow.repository.MemberRepository;
import com.gymflow.GymFlow.repository.UserRepository;

import java.util.List;

@Service
public class MemberServiceImpl implements MemberService{

	@Autowired
	private MemberRepository memberRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	public MemberResponse registerMember(MemberRequest request) {
		
		User user = userRepository.findById(request.getUserId()).orElseThrow(()->
		new UserNotFoundException("user not found with id: "+request.getUserId()));
		
		if(memberRepository.existsByUserId(user.getId())) {
			throw new RuntimeException("this user is already registered as a gym member");
		}
		Member member= new Member();
		member.setUser(user);
		member.setDateOfBirth(request.getDateOfBirth());
		member.setGender(request.getGender());
		member.setAddress(request.getAddress());
		if(request.getStatus()!=null) {
			member.setStatus(request.getStatus());
		}
		Member savedMember = memberRepository.save(member);
		return new MemberResponse(savedMember.getId(),
                savedMember.getUser().getId(),
                savedMember.getUser().getName(),
                savedMember.getUser().getEmail(),
                savedMember.getUser().getPhone(),
                savedMember.getDateOfBirth(),
                savedMember.getGender(),
                savedMember.getAddress(),
                savedMember.getJoiningDate(),
                savedMember.getStatus()
                );
 	}
	
	public MemberResponse getMemberById(Long id) {
		
		Member  member = memberRepository.findById(id).orElseThrow(()-> 
		new MemberNotFoundException("Member not found with id :"+id));
		
		return modelMapper.map(member, MemberResponse.class);
	}
	
	public List<MemberResponse> getAllMembers(){
			
		return memberRepository.findAll().stream().map(member ->
		new MemberResponse(member.getId(),
				member.getUser().getId(), member.getUser().getName(),
				member.getUser().getEmail(),
				member.getUser().getPhone(), member.getDateOfBirth(),
                member.getGender(),
                member.getAddress(),
                member.getJoiningDate(),
                member.getStatus()
       )).toList();
	}
	
	public MemberResponse updateMember(Long id , MemberRequest request) {
	

	    System.out.println("Member ID: " + id);
	    System.out.println("User ID: " + request.getUserId());

	    if (id == null) {
	        throw new IllegalArgumentException("Member ID cannot be null");
	    }

	    if (request.getUserId() == null) {
	        throw new IllegalArgumentException("User ID cannot be null");
	    }
		Member member = memberRepository.findById(id).orElseThrow(()-> 
		new MemberNotFoundException("Member not found with id :"+id));
		
		if(request.getUserId()!=null) {
		
		User user = userRepository.findById(request.getUserId()).orElseThrow(()->
		new UserNotFoundException("User not found with id :" + request.getUserId() ));
		
	    member.setUser(user);
		}
	    member.setDateOfBirth(request.getDateOfBirth());
	    member.setGender(request.getGender());
	    member.setAddress(request.getAddress());
	    member.setStatus(request.getStatus());
		
		Member updatedMember = memberRepository.save(member);
		return modelMapper.map(updatedMember, MemberResponse.class);
	}
	
	public void deleteById(Long id) {
		Member member = memberRepository.findById(id).orElseThrow(()-> 
		new MemberNotFoundException("Member not found with id :"+id));
		memberRepository.delete(member);
	}
}
