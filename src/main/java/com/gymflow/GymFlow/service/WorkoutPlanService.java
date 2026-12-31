package com.gymflow.GymFlow.service;

import java.util.List;

import com.gymflow.GymFlow.dto.WorkoutPlanRequest;
import com.gymflow.GymFlow.dto.WorkoutPlanResponse;

public interface WorkoutPlanService {

    WorkoutPlanResponse createWorkoutPlan(WorkoutPlanRequest request);

    List<WorkoutPlanResponse> getAllWorkoutPlans();

    WorkoutPlanResponse getWorkoutPlanById(Long id);

    WorkoutPlanResponse updateWorkoutPlan(Long id, WorkoutPlanRequest request);	

    void deleteWorkoutPlan(Long id);

    List<WorkoutPlanResponse> getWorkoutPlansByMemberId(Long memberId);

    List<WorkoutPlanResponse> getWorkoutPlansByTrainerId(Long trainerId);

    List<WorkoutPlanResponse> getWorkoutPlansByStatus(boolean active);
}