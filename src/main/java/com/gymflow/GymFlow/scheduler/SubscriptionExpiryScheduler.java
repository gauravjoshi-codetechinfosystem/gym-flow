package com.gymflow.GymFlow.scheduler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.gymflow.GymFlow.service.MemberSubscriptionService;

@Component
public class SubscriptionExpiryScheduler {
	
	@Autowired
	private MemberSubscriptionService service;
	
	@Scheduled(cron = "0 0 0 * * *", zone = "Asia/Kolkata")
	public void checkExpiredSubscription() {
		service.expireSubscriptions();
        System.out.println("Subscription expiry check completed");
	}
}

