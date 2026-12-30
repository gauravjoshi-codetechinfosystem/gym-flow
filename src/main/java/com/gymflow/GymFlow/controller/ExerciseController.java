package com.gymflow.GymFlow.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.gymflow.GymFlow.dto.ExerciseRequest;
import com.gymflow.GymFlow.dto.ExerciseResponse;
import com.gymflow.GymFlow.enums.MuscleGroup;
import com.gymflow.GymFlow.enums.DifficultyLevel;
import com.gymflow.GymFlow.service.ExerciseService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/exercises")
@RequiredArgsConstructor
public class ExerciseController {

    private final ExerciseService exerciseService;

    @PostMapping
    public ExerciseResponse createExercise(
            @RequestBody ExerciseRequest request) {

        return exerciseService.createExercise(request);
    }

    @GetMapping
    public List<ExerciseResponse> getAllExercises() {
        return exerciseService.getAllExercises();
    }

    @GetMapping("/{id}")
    public ExerciseResponse getExerciseById(@PathVariable Long id) {
        return exerciseService.getExerciseById(id);
    }

    @PutMapping("/{id}")
    public ExerciseResponse updateExercise(
            @PathVariable Long id,
            @RequestBody ExerciseRequest request) {

        return exerciseService.updateExercise(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteExercise(@PathVariable Long id) {
        exerciseService.deleteExercise(id);
    }

    @PatchMapping("/{id}/deactivate")
    public ExerciseResponse deactivateExercise(
            @PathVariable Long id) {

        return exerciseService.deactivateExercise(id);
    }

    @GetMapping("/muscle-group/{muscleGroup}")
    public List<ExerciseResponse> getExercisesByMuscleGroup(
            @PathVariable MuscleGroup muscleGroup) {

        return exerciseService.getExercisesByMuscleGroup(muscleGroup);
    }	

    @GetMapping("/difficulty/{difficultyLevel}")
    public List<ExerciseResponse> getExercisesByDifficultyLevel(
            @PathVariable DifficultyLevel difficultyLevel) {

        return exerciseService.getExercisesByDifficultyLevel(difficultyLevel);
    }

    @GetMapping("/active")
    public List<ExerciseResponse> getActiveExercises() {
        return exerciseService.getActiveExercises();
    }
}