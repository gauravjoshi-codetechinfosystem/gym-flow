package com.gymflow.GymFlow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gymflow.GymFlow.entity.Member;

public interface MemberRepository extends JpaRepository<Member, Long> {

	boolean existsByUserId(Long userId);
}
