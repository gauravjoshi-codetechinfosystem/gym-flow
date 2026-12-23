package com.gymflow.GymFlow.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.gymflow.GymFlow.enums.PaymentMethod;
import com.gymflow.GymFlow.enums.PaymentPurpose;
import com.gymflow.GymFlow.enums.PaymentStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name ="payments")
@Data
@NoArgsConstructor
public class Payment {
	 	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	 	
	 	@ManyToOne(fetch = FetchType.LAZY)
	 	@JoinColumn(name = "member_id")
	 	private Member member;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "subscription_id")
	    private MemberSubscription subscription;
	    
	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "target_plan_id")
	    private MembershipPlan targetPlan;

	    @Column(nullable = false, precision = 10, scale = 2)
	    private BigDecimal amount;

	    private LocalDateTime paymentDate;

	    @Enumerated(EnumType.STRING)
	    private PaymentMethod paymentMethod;

	    @Enumerated(EnumType.STRING)
	    private PaymentStatus paymentStatus;
	    
	    @Enumerated(EnumType.STRING)
	    private PaymentPurpose paymentPurpose;

	    private String transactionId;

}
