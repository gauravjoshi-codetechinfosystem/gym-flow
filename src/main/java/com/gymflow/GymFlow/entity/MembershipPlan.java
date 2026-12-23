package com.gymflow.GymFlow.entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "membership_plans")
@Data
@NoArgsConstructor
public class MembershipPlan {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id ;
	private String planName;
	private String description;
	private Integer durationInDays;
	private BigDecimal price;
	private Boolean active=true;
}



