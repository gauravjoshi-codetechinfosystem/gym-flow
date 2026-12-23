package com.gymflow.GymFlow.entity;

import java.time.LocalDate;

import com.gymflow.GymFlow.enums.MemberStatus;
import com.gymflow.GymFlow.enums.SubscriptionStatus;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="member_subscriptions")
@Setter
@Getter
@NoArgsConstructor
public class MemberSubscription {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "member_id", nullable=false)
	private Member member;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "plan_id", nullable = false)
	private MembershipPlan membershipPlan;
	
	private LocalDate startDate;
	private LocalDate endDate;

	private LocalDate freezeStartDate;
	private LocalDate freezeEndDate;
	
	
	@Enumerated(EnumType.STRING)
	private  SubscriptionStatus status =SubscriptionStatus.Active;
	
	
	@PrePersist
	public void onCreate() {
		if(startDate==null) {
			startDate=LocalDate.now();
		}
	}
	
}
