package com.gymflow.GymFlow.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

import org.modelmapper.internal.bytebuddy.asm.Advice.Return;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gymflow.GymFlow.dto.MemberResponse;
import com.gymflow.GymFlow.dto.PlanChangeResponse;
import com.gymflow.GymFlow.dto.SubscriptionRequest;
import com.gymflow.GymFlow.dto.SubscriptionResponse;
import com.gymflow.GymFlow.entity.Member;
import com.gymflow.GymFlow.entity.MemberSubscription;
import com.gymflow.GymFlow.entity.MembershipPlan;
import com.gymflow.GymFlow.enums.MemberStatus;
import com.gymflow.GymFlow.enums.SubscriptionStatus;
import com.gymflow.GymFlow.exception.AlreadySubscribedException;
import com.gymflow.GymFlow.exception.InactiveMembershipPlanException;
import com.gymflow.GymFlow.exception.MemberNotFoundException;
import com.gymflow.GymFlow.exception.MembershipPlanNotFoundException;
import com.gymflow.GymFlow.exception.SubscriptionNotFoundException;
import com.gymflow.GymFlow.repository.MemberRepository;
import com.gymflow.GymFlow.repository.MemberSubscriptionRepository;
import com.gymflow.GymFlow.repository.MembershipPlanRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;

@Service
@RequiredArgsConstructor
public class MemberSubscriptionServiceImp implements MemberSubscriptionService {

	@Autowired
	private MembershipPlanRepository planRepository;

	@Autowired
	private MemberSubscriptionRepository subscriptionRepository;

	@Autowired
	private MemberRepository memberRepository;

	private SubscriptionResponse mapToResponse(MemberSubscription subscription) {
		return new SubscriptionResponse(subscription.getId(), 
				subscription.getMember().getId(),
				subscription.getMember().getUser().getName(), 
				subscription.getMembershipPlan().getId(),
				subscription.getMembershipPlan().getPlanName(), 
				subscription.getMembershipPlan().getPrice(),
				subscription.getStartDate(), subscription.getEndDate(), 
				subscription.getFreezeStartDate(),
				subscription.getFreezeEndDate(), subscription.getStatus());
	}

	public SubscriptionResponse createSubscription(SubscriptionRequest request) {

		Member member = memberRepository.findById(request.getMemberId())
				.orElseThrow(() -> new MemberNotFoundException("Member not found witn id :" + request.getMemberId()));

		MembershipPlan plan = planRepository.findById(request.getPlanId()).orElseThrow(
				() -> new MembershipPlanNotFoundException("Plan not found with plan id :" + request.getPlanId()));
		if (Boolean.FALSE.equals(plan.getActive())) {
			throw new IllegalArgumentException("This membership plan is inactive");
		}

		LocalDate startDate = request.getStartDate() != null ? request.getStartDate() : LocalDate.now();
		LocalDate endDate = startDate.plusDays(plan.getDurationInDays());

		MemberSubscription subscription = new MemberSubscription();
		subscription.setMember(member);
		subscription.setMembershipPlan(plan);
		subscription.setStartDate(startDate);
		subscription.setEndDate(endDate);
		subscription.setStatus(
				request.getSubscriptionStatus() != null ? request.getSubscriptionStatus() : SubscriptionStatus.Active);

		MemberSubscription savedSubscription = subscriptionRepository.save(subscription);

		return mapToResponse(savedSubscription);
	}

	public List<SubscriptionResponse> getAllSubscription() {
		return subscriptionRepository.findAll().stream().map(this::mapToResponse).toList();
	}

	public SubscriptionResponse getSubscriptionById(Long id) {
		MemberSubscription subscription = subscriptionRepository.findById(id)
				.orElseThrow(() -> new SubscriptionNotFoundException("Subscription not found with id :" + id));
		return mapToResponse(subscription);
	}

	public SubscriptionResponse updateSubscriptionById(Long id, SubscriptionRequest request) {
		MemberSubscription subscription = subscriptionRepository.findById(id)
				.orElseThrow(() -> new SubscriptionNotFoundException("Subscription not found with id :" + id));

		Member member = memberRepository.findById(request.getMemberId())
				.orElseThrow(() -> new MemberNotFoundException("Member Not found with id :" + request.getMemberId()));

		MembershipPlan plan = planRepository.findById(request.getPlanId())
				.orElseThrow(() -> new MembershipPlanNotFoundException("Plan not found with id" + request.getPlanId()));

		if (Boolean.FALSE.equals(plan.getActive())) {
			throw new IllegalArgumentException("this membership plan is inactive");
		}

		LocalDate startDate = request.getStartDate() != null ? request.getStartDate() : subscription.getStartDate();
		LocalDate endDate = startDate.plusDays(plan.getDurationInDays());
		subscription.setMember(member);
		subscription.setMembershipPlan(plan);
		subscription.setStartDate(startDate);
		subscription.setEndDate(endDate);
		if (request.getSubscriptionStatus() != null) {
			subscription.setStatus(request.getSubscriptionStatus());
		}

		MemberSubscription updated = subscriptionRepository.save(subscription);
		return mapToResponse(updated);
	}

	public void deleteSubscription(Long id) {
		MemberSubscription subscription = subscriptionRepository.findById(id)
				.orElseThrow(() -> new SubscriptionNotFoundException("Subscription not found with id :" + id));
		subscriptionRepository.delete(subscription);
	}

	public SubscriptionResponse cancelSubscription(Long id) {
		MemberSubscription subscription = subscriptionRepository.findById(id)
				.orElseThrow(() -> new SubscriptionNotFoundException("Subscription not found with id :" + id));
		if (subscription.getStatus() != SubscriptionStatus.Active) {
			throw new IllegalArgumentException("Only active subscriptions can be cancelled");
		}

		subscription.setStatus(SubscriptionStatus.Cancelled);

		MemberSubscription saved = subscriptionRepository.save(subscription);

		return mapToResponse(saved);
	}

	public void expireSubscriptions() {
		List<MemberSubscription> subscriptions = subscriptionRepository
				.findByStatusAndEndDateBefore(SubscriptionStatus.Active, LocalDate.now());
		for (MemberSubscription subscription : subscriptions) {
			subscription.setStatus(SubscriptionStatus.Expired);
		}
		subscriptionRepository.saveAll(subscriptions);
	}

	public SubscriptionResponse renewSubscription(Long id) {
		MemberSubscription oldSubscription = subscriptionRepository.findById(id)
				.orElseThrow(() -> new SubscriptionNotFoundException("Subscription not found with id : " + id));

		if (oldSubscription.getStatus() != SubscriptionStatus.Expired) {
			throw new IllegalArgumentException("Subscription is not expired for renewal");
		}
		MemberSubscription newSubscription = new MemberSubscription();
		newSubscription.setMember(oldSubscription.getMember());
		newSubscription.setMembershipPlan(oldSubscription.getMembershipPlan());
		newSubscription.setStartDate(LocalDate.now());
		newSubscription.setEndDate(LocalDate.now().plusDays(oldSubscription.getMembershipPlan().getDurationInDays()));
		newSubscription.setStatus(SubscriptionStatus.Active);
		MemberSubscription saved = subscriptionRepository.save(newSubscription);
		return mapToResponse(saved);
	}

	public List<SubscriptionResponse> getSubscriptionByMemberId(Long memberId) {
		List<MemberSubscription> subscriptions = subscriptionRepository.findByMember_Id(memberId);
		return subscriptions.stream().map(this::mapToResponse).toList();
	}

	public SubscriptionResponse getActiveSubscriptionByMemberId(Long memberId) {

	    MemberSubscription subscription = subscriptionRepository
	            .findByMember_IdAndStatus(memberId, SubscriptionStatus.Active)
	            .orElseThrow(() -> new InactiveMembershipPlanException(
	                    "No active subscription found for memberId: " + memberId));

	    return mapToResponse(subscription);
	}

	public List<SubscriptionResponse> getSubscriptionByStatus(SubscriptionStatus status) {
		List<MemberSubscription> subscriptions = subscriptionRepository.findByStatus(status);
		return subscriptions.stream().map(this::mapToResponse).toList();
	}

	public long getRemainingDays(Long id) {
		MemberSubscription subscription = subscriptionRepository.findById(id)
				.orElseThrow(() -> new SubscriptionNotFoundException("Subscription not found with id :" + id));
		if (subscription.getStatus() != SubscriptionStatus.Active) {
			throw new IllegalArgumentException("Remaining days available only for active subscriptions");
		}
		LocalDate today = LocalDate.now();
		Long remainingDays = ChronoUnit.DAYS.between(today, subscription.getEndDate());
		return Math.max(0, remainingDays);

	}

	public SubscriptionResponse freezeSubscription(Long id, int freezeDays) {
		MemberSubscription subscription = subscriptionRepository.findById(id)
				.orElseThrow(() -> new SubscriptionNotFoundException("Subscription not found with id :" + id));
		if (subscription.getStatus() != SubscriptionStatus.Active) {
			throw new InactiveMembershipPlanException("Only active subscriptions can be frozen");
		}
		if (freezeDays <= 0) {
			throw new IllegalArgumentException("Frozen days must be greater than zero");
		}
		LocalDate frozenStart = LocalDate.now();
		LocalDate frozenEnd = frozenStart.plusDays(freezeDays);

		subscription.setFreezeEndDate(frozenStart);
		subscription.setFreezeEndDate(frozenEnd);
		subscription.setStatus(SubscriptionStatus.Frozen);
		subscription.setEndDate(subscription.getEndDate().plusDays(freezeDays));

		MemberSubscription saved = subscriptionRepository.save(subscription);
		return mapToResponse(saved);
	}

	public void resumeFrozenSubscriptions() {
		List<MemberSubscription> subscriptions = subscriptionRepository
				.findByStatusAndFreezeEndDateLessThanEqual(SubscriptionStatus.Frozen, LocalDate.now());
		for (MemberSubscription subscription : subscriptions) {
			subscription.setStatus(SubscriptionStatus.Active);
			subscription.setFreezeStartDate(null);
			subscription.setFreezeEndDate(null);
			subscriptionRepository.save(subscription);
		}
	}

	public PlanChangeResponse changeMembershipPlan(Long subscriptionId, Long newPlanId) {
		MemberSubscription subscription = subscriptionRepository.findById(subscriptionId).orElseThrow(
				() -> new SubscriptionNotFoundException("Subscription Not found with id :" + subscriptionId));

		if (subscription.getMembershipPlan().getId().equals(newPlanId)) {
			throw new AlreadySubscribedException("Member is already subscribes to this plan");
		}
		LocalDate today = LocalDate.now();
		if (subscription.getStatus() != SubscriptionStatus.Active) {
			throw new InactiveMembershipPlanException("Only active subscription can change plans");
		}
		LocalDate freezeStart = subscription.getFreezeStartDate();
		LocalDate freezeEnd = subscription.getFreezeEndDate();
		if ((freezeStart == null && freezeEnd != null) || (freezeStart != null && freezeEnd == null)) {
			throw new IllegalStateException("Both freeze start and end dates must be set");
		}

		if ((freezeStart == null && freezeEnd != null) || (freezeStart != null && freezeEnd == null)) {
			throw new IllegalStateException("Both freeze start and end dates must be set");
		}

		if (freezeStart != null && freezeEnd != null) {

			if (freezeEnd.isBefore(freezeStart)) {
				throw new IllegalStateException("Invalid freeze date range");
			}

			if (!today.isBefore(freezeStart) && !today.isAfter(freezeEnd)) {
				throw new IllegalArgumentException("Cannot change membership plan while subscription is frozen");
			}
		}

		MembershipPlan newPlan = planRepository.findById(newPlanId).orElseThrow(
				() -> new MembershipPlanNotFoundException("Membership Plan not found with id :" + newPlanId));
		if (!Boolean.TRUE.equals(newPlan.getActive())) {
			throw new InactiveMembershipPlanException("Selected membershipPlan is inactive");
		}
		BigDecimal currentPrice = subscription.getMembershipPlan().getPrice();
		String oldPlanName = subscription.getMembershipPlan().getPlanName();
		BigDecimal newPlanPrice = newPlan.getPrice();
		String changeType;
		if (newPlanPrice.compareTo(currentPrice) > 0) {
			changeType = "UPGRADE";
		} else {
			changeType = "DOWNGRADE";
		}
		BigDecimal priceDifference = newPlanPrice.subtract(currentPrice);
		long remainingDays = ChronoUnit.DAYS.between(LocalDate.now(), subscription.getEndDate());
		if (remainingDays <= 0) {
			throw new IllegalArgumentException("Subscription has no remaining days");
		}

		BigDecimal oldDailyPrice = currentPrice.divide(
				BigDecimal.valueOf(subscription.getMembershipPlan().getDurationInDays()), 4, RoundingMode.HALF_UP);

		BigDecimal newDailyPrice = newPlanPrice.divide(BigDecimal.valueOf(newPlan.getDurationInDays()), 4,
				RoundingMode.HALF_UP);

		BigDecimal dailyPriceDifference = newDailyPrice.subtract(oldDailyPrice);

		BigDecimal proratedAmount = dailyPriceDifference.multiply(BigDecimal.valueOf(remainingDays)).setScale(2,
				RoundingMode.HALF_UP);

		BigDecimal amountToPay = BigDecimal.ZERO;
		BigDecimal memberCredit = BigDecimal.ZERO;

		if (proratedAmount.compareTo(BigDecimal.ZERO) > 0) {
			amountToPay = proratedAmount;
		} else if (proratedAmount.compareTo(BigDecimal.ZERO) < 0) {
			memberCredit = proratedAmount.abs();
		}

		subscription.setMembershipPlan(newPlan);
		subscriptionRepository.save(subscription);
		return new PlanChangeResponse(subscription.getId(), changeType, oldPlanName, currentPrice,
				newPlan.getPlanName(), newPlanPrice, priceDifference, proratedAmount, amountToPay, memberCredit,
				"Membership Plan changed successfully");
	}

	public PlanChangeResponse calculatePlanChange(Long subscriptionId, Long newPlanId) {

		MemberSubscription subscription = subscriptionRepository.findById(subscriptionId).orElseThrow(
				() -> new SubscriptionNotFoundException("Subscription Not found with id :" + subscriptionId));

		if (subscription.getMembershipPlan().getId().equals(newPlanId)) {
			throw new AlreadySubscribedException("Member is already subscribes to this plan");
		}
		LocalDate today = LocalDate.now();
		if (subscription.getStatus() != SubscriptionStatus.Active) {
			throw new InactiveMembershipPlanException("Only active subscription can change plans");
		}
		LocalDate freezeStart = subscription.getFreezeStartDate();
		LocalDate freezeEnd = subscription.getFreezeEndDate();
		if ((freezeStart == null && freezeEnd != null) || (freezeStart != null && freezeEnd == null)) {
			throw new IllegalStateException("Both freeze start and end dates must be set");
		}

		if ((freezeStart == null && freezeEnd != null) || (freezeStart != null && freezeEnd == null)) {
			throw new IllegalStateException("Both freeze start and end dates must be set");
		}

		if (freezeStart != null && freezeEnd != null) {

			if (freezeEnd.isBefore(freezeStart)) {
				throw new IllegalStateException("Invalid freeze date range");
			}

			if (!today.isBefore(freezeStart) && !today.isAfter(freezeEnd)) {
				throw new IllegalArgumentException("Cannot change membership plan while subscription is frozen");
			}
		}

		MembershipPlan newPlan = planRepository.findById(newPlanId).orElseThrow(
				() -> new MembershipPlanNotFoundException("Membership Plan not found with id :" + newPlanId));
		if (!Boolean.TRUE.equals(newPlan.getActive())) {
			throw new InactiveMembershipPlanException("Selected membershipPlan is inactive");
		}
		BigDecimal currentPrice = subscription.getMembershipPlan().getPrice();
		String oldPlanName = subscription.getMembershipPlan().getPlanName();
		BigDecimal newPlanPrice = newPlan.getPrice();
		String changeType;
		if (newPlanPrice.compareTo(currentPrice) > 0) {
			changeType = "UPGRADE";
		} else {
			changeType = "DOWNGRADE";
		}
		BigDecimal priceDifference = newPlanPrice.subtract(currentPrice);
		long remainingDays = ChronoUnit.DAYS.between(LocalDate.now(), subscription.getEndDate());
		if (remainingDays <= 0) {
			throw new IllegalArgumentException("Subscription has no remaining days");
		}

		BigDecimal oldDailyPrice = currentPrice.divide(
				BigDecimal.valueOf(subscription.getMembershipPlan().getDurationInDays()), 4, RoundingMode.HALF_UP);

		BigDecimal newDailyPrice = newPlanPrice.divide(BigDecimal.valueOf(newPlan.getDurationInDays()), 4,
				RoundingMode.HALF_UP);

		BigDecimal dailyPriceDifference = newDailyPrice.subtract(oldDailyPrice);

		BigDecimal proratedAmount = dailyPriceDifference.multiply(BigDecimal.valueOf(remainingDays)).setScale(2,
				RoundingMode.HALF_UP);

		BigDecimal amountToPay = BigDecimal.ZERO;
		BigDecimal memberCredit = BigDecimal.ZERO;

		if (proratedAmount.compareTo(BigDecimal.ZERO) > 0) {
			amountToPay = proratedAmount;
		} else if (proratedAmount.compareTo(BigDecimal.ZERO) < 0) {
			memberCredit = proratedAmount.abs();
		}

		return new PlanChangeResponse(subscription.getId(), changeType, oldPlanName, currentPrice,
				newPlan.getPlanName(), newPlanPrice, priceDifference, proratedAmount, amountToPay, memberCredit,
				"Plan changed price calculated successfully");
	}

}
