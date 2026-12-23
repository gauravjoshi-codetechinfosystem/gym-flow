package com.gymflow.GymFlow.scheduler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.gymflow.GymFlow.service.MemberSubscriptionService;

import lombok.RequiredArgsConstructor;

@Component
public class SubscriptionResumeScheduler {

	@Autowired
	private MemberSubscriptionService service;
	
	@Scheduled(cron = "0 0 0 * * *")
	public void resumeSubscriptionScheduler() {
		service.resumeFrozenSubscriptions();
	}
}
