package com.gymflow.GymFlow.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.gymflow.GymFlow.dto.ExerciseRequest;
import com.gymflow.GymFlow.dto.ExerciseResponse;

import com.gymflow.GymFlow.enums.DifficultyLevel;
import com.gymflow.GymFlow.enums.MuscleGroup;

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
    public String deleteExercise(@PathVariable Long id) {
        exerciseService.deleteExercise(id);
        return "Exercise deleted successfully";
    }
    @GetMapping("/muscle-group/{muscleGroup}")
    public List<ExerciseResponse> getByMuscleGroup(
            @PathVariable MuscleGroup muscleGroup) {

        return exerciseService.getExercisesByMuscleGroup(muscleGroup);
    }

    @GetMapping("/difficulty/{level}")
    public List<ExerciseResponse> getByDifficulty(
            @PathVariable DifficultyLevel level) {
    	
        return exerciseService.getExercisesByDifficulty(level);
    }
}