package com.gymflow.GymFlow.controller;

import java.util.List;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gymflow.GymFlow.dto.PaymentRequest;
import com.gymflow.GymFlow.dto.PaymentResponse;
import com.gymflow.GymFlow.enums.PaymentStatus;
import com.gymflow.GymFlow.repository.PaymentRepository;
import com.gymflow.GymFlow.service.PaymentService;


@RestController
@RequestMapping("/api/payments")
public class PaymentController {

	@Autowired
	private PaymentService paymentService;
	
	@PostMapping
	public ResponseEntity<PaymentResponse> createPayment(@RequestBody PaymentRequest request){
		PaymentResponse response = paymentService.createPayment(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<PaymentResponse> getPaymentById(@PathVariable Long id){
		PaymentResponse response = paymentService.getPaymentById(id);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
	
	@GetMapping
	public ResponseEntity<List<PaymentResponse>> getAllPayments(){
		List<PaymentResponse> response=paymentService.getAllPayments();
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/subscription/{subscriptionId}")
	public ResponseEntity<List<PaymentResponse>> getPaymentBySubscriptionId(@PathVariable Long subscriptionId){
		List<PaymentResponse> response = paymentService.getPaymentsBySubscriptionId(subscriptionId);
		return ResponseEntity.ok(response);
	}
	
	@PutMapping("{paymentId}/status")
	public ResponseEntity<PaymentResponse> updatePaymentStatus(@PathVariable Long paymentId,@RequestParam PaymentStatus status){
		PaymentResponse response = paymentService.updatePaymentStatus(paymentId, status);
		return ResponseEntity.ok(response);
	}
	
	@PutMapping("{paymentId}/success")
	public ResponseEntity<PaymentResponse> processPaymentSuccess(@PathVariable Long paymentId){
		PaymentResponse response = paymentService.processPaymentSuccess(paymentId);
		return ResponseEntity.ok(response);
	}
	
	@PutMapping("/{paymentId}/failure")
	public ResponseEntity<PaymentResponse> processPaymentFailure(@PathVariable Long paymentId){
		PaymentResponse response = paymentService.processPaymentFailure(paymentId);
		return ResponseEntity.ok(response);
	}
	@PutMapping("/{paymentId}/refund")
	public ResponseEntity<PaymentResponse> processPaymentRefund(@PathVariable Long paymentId){
		PaymentResponse response = paymentService.processPaymentRefund(paymentId);
		return ResponseEntity.ok(response);
	}
	@GetMapping("/member/{memberId}")	
	public ResponseEntity<List<PaymentResponse>> getPaymentsByMemberId(@PathVariable Long memberId){
		return ResponseEntity.ok(paymentService.getPaymentsByMemberId(memberId));
	}
	@GetMapping("/status/{status}")
	public ResponseEntity<List<PaymentResponse>> getPaymentsByStatus(@PathVariable PaymentStatus status){
		return ResponseEntity.ok(paymentService.getPaymentsByStatus(status));
	}
	@GetMapping("/transaction/{transactionId}")
	public ResponseEntity<PaymentResponse> getPaymentByTransactionId(@PathVariable String transactionId){
		return ResponseEntity.ok(paymentService.getPaymentByTransactionId(transactionId));
	}
}

