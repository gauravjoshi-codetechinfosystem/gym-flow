package com.gymflow.GymFlow.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;	
import org.springframework.data.jpa.repository.JpaRepository;

import com.gymflow.GymFlow.entity.MemberSubscription;
import com.gymflow.GymFlow.enums.SubscriptionStatus;

public interface MemberSubscriptionRepository extends JpaRepository<MemberSubscription, Long> {

	List<MemberSubscription> findByStatusAndEndDateBefore(
			SubscriptionStatus status,
			LocalDate date
			);
	
	List<MemberSubscription> findByMember_Id(Long id);
	Optional<MemberSubscription> findByMember_IdAndStatus(Long id , SubscriptionStatus status);
	List<MemberSubscription> findByStatus(SubscriptionStatus status);
	List<MemberSubscription> findByStatusAndFreezeEndDateLessThanEqual(SubscriptionStatus status,LocalDate date);
	
}
