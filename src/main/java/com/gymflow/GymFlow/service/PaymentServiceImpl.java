package com.gymflow.GymFlow.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.aot.nativex.NativeConfigurationWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gymflow.GymFlow.dto.PaymentRequest;
import com.gymflow.GymFlow.dto.PaymentResponse;
import com.gymflow.GymFlow.dto.PlanChangeResponse;
import com.gymflow.GymFlow.dto.SubscriptionRequest;
import com.gymflow.GymFlow.dto.SubscriptionResponse;
import com.gymflow.GymFlow.entity.Member;
import com.gymflow.GymFlow.entity.MemberSubscription;
import com.gymflow.GymFlow.entity.MembershipPlan;
import com.gymflow.GymFlow.entity.Payment;
import com.gymflow.GymFlow.enums.PaymentPurpose;
import com.gymflow.GymFlow.enums.PaymentStatus;
import com.gymflow.GymFlow.exception.MemberNotFoundException;
import com.gymflow.GymFlow.exception.MembershipPlanNotFoundException;
import com.gymflow.GymFlow.exception.PaymentNotFoundException;
import com.gymflow.GymFlow.exception.SubscriptionNotFoundException;
import com.gymflow.GymFlow.repository.MemberRepository;
import com.gymflow.GymFlow.repository.MemberSubscriptionRepository;
import com.gymflow.GymFlow.repository.MembershipPlanRepository;
import com.gymflow.GymFlow.repository.PaymentRepository;

@Service
public class PaymentServiceImpl implements PaymentService {

	@Autowired
	private PaymentRepository paymentRepository;

	@Autowired
	private MemberSubscriptionRepository subscriptionRepository;

	@Autowired
	private MemberRepository memberRepository;

	@Autowired
	private MemberSubscriptionService subscriptionService;
	
	@Autowired
	private MembershipPlanRepository planRepository;

	private PaymentResponse mapToResponse(Payment payment) {
		return new PaymentResponse(
		        payment.getId(),

		        payment.getMember() != null
		            ? payment.getMember().getId() : null,

		        payment.getSubscription() != null
		            ? payment.getSubscription().getId() : null,

		        payment.getTargetPlan() != null
		            ? payment.getTargetPlan().getId() : null,

		        payment.getAmount(),
		        payment.getPaymentDate(),
		        payment.getPaymentMethod(),
		        payment.getPaymentStatus(),
		        payment.getPaymentPurpose(),
		        payment.getTransactionId()
		    );
	}

	@Transactional
	public PaymentResponse createPayment(PaymentRequest request) {

		if (request.getPaymentPurpose() == null) {
			throw new IllegalArgumentException("Payment purpose is required");
		}
		if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
			throw new IllegalArgumentException("Payment amount must be greater than zero");
		}

		Payment payment = new Payment();
		payment.setAmount(request.getAmount());
		payment.setPaymentMethod(request.getPaymentMethod());
		payment.setPaymentPurpose(request.getPaymentPurpose());
		payment.setPaymentStatus(PaymentStatus.PENDING);
		payment.setPaymentDate(LocalDateTime.now());

		switch (request.getPaymentPurpose()) {
		case NEW_SUBSCRIPTION -> {
			Member member = memberRepository.findById(request.getMemberId()).orElseThrow(
					() -> new MemberNotFoundException("Member not found with id :" + request.getMemberId()));
			MembershipPlan plan = planRepository.findById(request.getPlanId()).orElseThrow(
					() -> new MembershipPlanNotFoundException("Plan not found with id :" + request.getPlanId()));
			if(request.getAmount().compareTo(plan.getPrice())!=0) {
				throw new IllegalArgumentException("Payment amount not match with plan price");
			}
			if (!Boolean.TRUE.equals(plan.getActive())) {
				throw new IllegalArgumentException("Membership plan is inactive");
			}
			payment.setMember(member);
			payment.setTargetPlan(plan);
		}
		case RENEWAL -> {
			MemberSubscription subscription = subscriptionRepository.findById(request.getSubscriptionId())
					.orElseThrow(() -> new SubscriptionNotFoundException(
							"Subscription not found with id : " + request.getSubscriptionId()));
			if(request.getAmount().compareTo(subscription.getMembershipPlan().getPrice())!=0) {
				throw new IllegalArgumentException("Renewal amount must match with plan price");
			}
			payment.setSubscription(subscription);
			payment.setMember(subscription.getMember());
			payment.setTargetPlan(subscription.getMembershipPlan());
		}
		case PLAN_UPGRADE -> {
			MemberSubscription subscription = subscriptionRepository.findById(request.getSubscriptionId())
					.orElseThrow(() -> new SubscriptionNotFoundException(
							"Subscription not found with id : " + request.getSubscriptionId()));

			MembershipPlan newPlan = planRepository.findById(request.getNewPlanId())
					.orElseThrow(() -> new MembershipPlanNotFoundException("New Membership Plan Not found"));
			PlanChangeResponse preview = subscriptionService.calculatePlanChange(subscription.getId(), newPlan.getId());
			if(preview.getAmountToPay().compareTo(request.getAmount())!=0) {
				throw new IllegalArgumentException("Payment amount does not match Plan-change amount");
			}
			if (!Boolean.TRUE.equals(newPlan.getActive())) {
				throw new IllegalArgumentException("New membership plan is inactive");
			}
			if(newPlan.getPrice().compareTo(
					subscription.getMembershipPlan().getPrice())<=0
					){
						throw new IllegalArgumentException("Selected plan is not a upgrade");
					}
			payment.setSubscription(subscription);
			payment.setMember(subscription.getMember());
			payment.setTargetPlan(newPlan);
		}
		case PLAN_DOWNGRADE->{
			MemberSubscription subscription = subscriptionRepository.findById(request.getSubscriptionId())
					.orElseThrow(() -> new SubscriptionNotFoundException(
							"Subscription not found with id : " + request.getSubscriptionId()));

			MembershipPlan newPlan = planRepository.findById(request.getNewPlanId())
					.orElseThrow(() -> new MembershipPlanNotFoundException("New Membership Plan Not found"));
			PlanChangeResponse preview = subscriptionService.calculatePlanChange(subscription.getId(), newPlan.getId());
			if(preview.getAmountToPay().compareTo(request.getAmount())!=0) {
				throw new IllegalArgumentException("Payment amount does not match Plan-change amount");
			}
			if (!Boolean.TRUE.equals(newPlan.getActive())) {
				throw new IllegalArgumentException("New membership plan is inactive");
			}
			if(newPlan.getPrice().compareTo(
					subscription.getMembershipPlan().getPrice())>=0
					){
						throw new IllegalArgumentException("Selected plan is not a downgrade");
					}
			payment.setSubscription(subscription);
			payment.setMember(subscription.getMember());
			payment.setTargetPlan(newPlan);
		}
		}

		Payment savedPayment = paymentRepository.save(payment);
		return mapToResponse(savedPayment);
	}

	@Transactional(readOnly = true)
	public PaymentResponse getPaymentById(Long id) {
		Payment payment = paymentRepository.findById(id)
				.orElseThrow(() -> new PaymentNotFoundException("Payment not found with id :" + id));
		return mapToResponse(payment);
	}

	@Transactional(readOnly = true)	
	public List<PaymentResponse> getAllPayments() {
		List<Payment> payments = paymentRepository.findAll();
		return payments.stream().map(payment -> mapToResponse(payment)).toList();
	}

	@Transactional(readOnly = true)
	public List<PaymentResponse> getPaymentsBySubscriptionId(Long subscriptionId) {
		subscriptionRepository.findById(subscriptionId).orElseThrow(
				() -> new SubscriptionNotFoundException("Subscription not found with id :" + subscriptionId));

		List<Payment> payments = paymentRepository.findBySubscriptionId(subscriptionId);

		return payments.stream().map(payment -> mapToResponse(payment)).toList();

	}

	@Transactional
	public PaymentResponse updatePaymentStatus(Long paymentId, PaymentStatus status) {
		Payment payment = paymentRepository.findById(paymentId)
				.orElseThrow(() -> new PaymentNotFoundException("Payment not found with id :" + paymentId));
		if (payment.getPaymentStatus() != PaymentStatus.PENDING) {
			throw new IllegalArgumentException("Only pending payments can be updated");
		}
		if (status != PaymentStatus.SUCCESS && status != PaymentStatus.FAILED) {
			new IllegalArgumentException("Invalid payment status");
		}
		payment.setPaymentStatus(status);
		Payment updated = paymentRepository.save(payment);
		return mapToResponse(updated);
	}
	
	@Transactional
	public PaymentResponse processPaymentSuccess(Long paymentId) {

		Payment payment = paymentRepository.findById(paymentId).
				orElseThrow(()-> new PaymentNotFoundException("Payment not found with id :" +paymentId));
		
		if(payment.getPaymentStatus()!=PaymentStatus.PENDING) {
			throw new IllegalArgumentException("Only pending can be processed");
		}
		
		if (payment.getPaymentPurpose() == PaymentPurpose.NEW_SUBSCRIPTION) {

		    SubscriptionRequest request = new SubscriptionRequest();

		    request.setMemberId(payment.getMember().getId());
		    request.setPlanId(payment.getTargetPlan().getId());
		    request.setStartDate(LocalDate.now());

		    SubscriptionResponse response =
		            subscriptionService.createSubscription(request);

		    System.out.println("Created Subscription ID: " + response.getId());

		    payment.setSubscription(
		        subscriptionRepository.findById(response.getId())
		            .orElseThrow(() -> new IllegalArgumentException(
		                "Subscription not found"))
		    );
		}else if(payment.getPaymentPurpose()==PaymentPurpose.RENEWAL) {
			Long oldSubscriptionId=payment.getSubscription().getId();
			SubscriptionResponse response = subscriptionService.renewSubscription(oldSubscriptionId);
			MemberSubscription newSubscription = subscriptionRepository.findById(response.getId()).
					orElseThrow(()-> new IllegalArgumentException("New subscription not found with id"));
			payment.setSubscription(newSubscription);
		}
		
		if(payment.getPaymentPurpose()==PaymentPurpose.PLAN_UPGRADE || 
				payment.getPaymentPurpose()==PaymentPurpose.PLAN_DOWNGRADE
				) {
			Long subscriptionId=payment.getSubscription().getId();
			Long newPlanId= payment.getTargetPlan().getId();
			
			PlanChangeResponse preview= subscriptionService.calculatePlanChange(subscriptionId, newPlanId);
			
			if(preview.getAmountToPay().compareTo(payment.getAmount())!=0) {
				throw new IllegalArgumentException("Payment amount does not match the current plan-change amount");
			}
			subscriptionService.changeMembershipPlan(subscriptionId, newPlanId);
			
		}
		payment.setTransactionId("TXN-" + UUID.randomUUID());
		payment.setPaymentStatus(PaymentStatus.SUCCESS);
		Payment savedPayment =paymentRepository.save(payment);
		return mapToResponse(savedPayment);
	}
	
	
	@Transactional
	public PaymentResponse processPaymentFailure(Long paymentId) {
		Payment payment=paymentRepository.findById(paymentId).
				orElseThrow(()-> new PaymentNotFoundException("payment not find with id :"+paymentId));
		if(payment.getPaymentStatus()!=PaymentStatus.PENDING) {
			throw new IllegalArgumentException("Only pending payments can be marked as failed");
		}
		payment.setPaymentStatus(PaymentStatus.FAILED);
		Payment saved = paymentRepository.save(payment);
		return mapToResponse(saved);
	}
	
	@Transactional
	public PaymentResponse processPaymentRefund(Long paymentId) {
		Payment payment = paymentRepository.findById(paymentId).
				orElseThrow(()-> new PaymentNotFoundException("payment not found with id :"+paymentId));
		if(payment.getPaymentStatus()!=PaymentStatus.SUCCESS) {
			throw new IllegalArgumentException("only successful payment can be refunded");
		}
		payment.setPaymentStatus(PaymentStatus.REFUNDED);
		Payment savedPayment = paymentRepository.save(payment);
		return mapToResponse(savedPayment);
	}
	
	public List<PaymentResponse> getPaymentsByMemberId(Long memberId) {
		return paymentRepository.findByMemberId(memberId).stream().map(this::mapToResponse).toList();
	}
	public List<PaymentResponse> getPaymentsByStatus(PaymentStatus status){
		return paymentRepository.findByPaymentStatus(status).stream().map(this::mapToResponse).toList();
	}	
	public PaymentResponse getPaymentByTransactionId(String transactionId){
		Payment payment = paymentRepository.findByTransactionId(transactionId).
				orElseThrow(()-> new IllegalArgumentException("Payment not found with transactionId :"+transactionId));
		return mapToResponse(payment);
	}
}	
