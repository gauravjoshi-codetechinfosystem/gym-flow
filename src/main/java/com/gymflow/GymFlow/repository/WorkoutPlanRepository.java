package com.gymflow.GymFlow.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gymflow.GymFlow.entity.WorkoutPlan;

@Repository
public interface WorkoutPlanRepository
        extends JpaRepository<WorkoutPlan, Long> {

    List<WorkoutPlan> findByMember_Id(Long memberId);

    List<WorkoutPlan> findByTrainer_Id(Long trainerId);

    List<WorkoutPlan> findByActive(boolean active);
}