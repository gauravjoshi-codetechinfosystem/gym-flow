package com.gymflow.GymFlow.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gymflow.GymFlow.entity.WorkoutExercise;


public interface WorkoutExerciseRepository extends JpaRepository<WorkoutExercise, Long> {

    List<WorkoutExercise> findByWorkoutPlan_Id(Long workoutPlanId);
    void deleteByWorkoutPlan_Id(Long workoutPlanId);
}