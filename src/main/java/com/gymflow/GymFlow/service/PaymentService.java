package com.gymflow.GymFlow.service;

import java.util.List;

import com.gymflow.GymFlow.dto.PaymentRequest;
import com.gymflow.GymFlow.dto.PaymentResponse;
import com.gymflow.GymFlow.enums.PaymentStatus;

public interface PaymentService {
	
	PaymentResponse createPayment(PaymentRequest request);
    PaymentResponse getPaymentById(Long id);
    List<PaymentResponse> getAllPayments();
    List<PaymentResponse> getPaymentsBySubscriptionId(Long subscriptionId);
    
    PaymentResponse updatePaymentStatus(Long paymentId, PaymentStatus status);
    PaymentResponse processPaymentSuccess(Long paymentId);
    PaymentResponse processPaymentFailure(Long paymentId);
    PaymentResponse processPaymentRefund(Long paymentId);
    List<PaymentResponse> getPaymentsByMemberId(Long memberId);
    List<PaymentResponse> getPaymentsByStatus(PaymentStatus status);
    PaymentResponse getPaymentByTransactionId(String transactionId);

}
