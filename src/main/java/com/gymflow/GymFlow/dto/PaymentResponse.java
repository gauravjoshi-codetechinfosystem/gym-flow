package com.gymflow.GymFlow.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.gymflow.GymFlow.enums.PaymentMethod;
import com.gymflow.GymFlow.enums.PaymentPurpose;
import com.gymflow.GymFlow.enums.PaymentStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class PaymentResponse {
	private Long id;
	private Long memberId;
    private Long subscriptionId;
	private Long targetPlanId;
    private BigDecimal amount;
    private LocalDateTime paymentDate;
    
    private PaymentMethod paymentMethod;

    private PaymentStatus paymentStatus;

    private PaymentPurpose paymentPurpose;
    private String transactionId;
}
