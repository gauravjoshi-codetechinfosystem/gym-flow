package com.gymflow.GymFlow.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.gymflow.GymFlow.dto.WorkoutPlanRequest;
import com.gymflow.GymFlow.dto.WorkoutPlanResponse;
import com.gymflow.GymFlow.service.WorkoutPlanService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/workout-plans")
@RequiredArgsConstructor
public class WorkoutPlanController {

    private final WorkoutPlanService workoutPlanService;

    @PostMapping
    public ResponseEntity<WorkoutPlanResponse> createWorkoutPlan(
            @RequestBody WorkoutPlanRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(workoutPlanService.createWorkoutPlan(request));
    }

    @GetMapping
    public ResponseEntity<List<WorkoutPlanResponse>> getAllWorkoutPlans() {

        return ResponseEntity.ok(
                workoutPlanService.getAllWorkoutPlans());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkoutPlanResponse> getWorkoutPlanById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                workoutPlanService.getWorkoutPlanById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkoutPlanResponse> updateWorkoutPlan(
            @PathVariable Long id,
            @RequestBody WorkoutPlanRequest request) {

        return ResponseEntity.ok(
                workoutPlanService.updateWorkoutPlan(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkoutPlan(
            @PathVariable Long id) {

        workoutPlanService.deleteWorkoutPlan(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<WorkoutPlanResponse>> getWorkoutPlansByMemberId(
            @PathVariable Long memberId) {

        return ResponseEntity.ok(
                workoutPlanService.getWorkoutPlansByMemberId(memberId));
    }

    @GetMapping("/trainer/{trainerId}")
    public ResponseEntity<List<WorkoutPlanResponse>> getWorkoutPlansByTrainerId(
            @PathVariable Long trainerId) {

        return ResponseEntity.ok(
                workoutPlanService.getWorkoutPlansByTrainerId(trainerId));
    }

    @GetMapping("/status/{active}")
    public ResponseEntity<List<WorkoutPlanResponse>> getWorkoutPlansByStatus(
            @PathVariable boolean active) {

        return ResponseEntity.ok(
                workoutPlanService.getWorkoutPlansByStatus(active));
    }
}