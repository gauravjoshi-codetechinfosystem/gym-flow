package com.gymflow.GymFlow.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gymflow.GymFlow.entity.Payment;
import com.gymflow.GymFlow.enums.PaymentStatus;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

	List<Payment> findBySubscriptionId(Long subscriptionId);
	List<Payment> findByPaymentStatus(PaymentStatus status);
	Optional<Payment> findByTransactionId(String transactionId);
	List<Payment> findByMemberId(Long memberId);
}
