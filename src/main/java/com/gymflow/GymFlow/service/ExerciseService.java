package com.gymflow.GymFlow.service;

import java.util.List;

import com.gymflow.GymFlow.dto.ExerciseRequest;
import com.gymflow.GymFlow.dto.ExerciseResponse;
import com.gymflow.GymFlow.enums.MuscleGroup;
import com.gymflow.GymFlow.enums.DifficultyLevel;

public interface ExerciseService {

    ExerciseResponse createExercise(ExerciseRequest request);
    List<ExerciseResponse> getAllExercises();
    ExerciseResponse getExerciseById(Long id);
    ExerciseResponse updateExercise(Long id, ExerciseRequest request);
    void deleteExercise(Long id);
    ExerciseResponse deactivateExercise(Long id);
    
    List<ExerciseResponse> getExercisesByMuscleGroup(MuscleGroup muscleGroup);
    List<ExerciseResponse> getExercisesByDifficultyLevel(DifficultyLevel difficultyLevel);

    List<ExerciseResponse> getActiveExercises();
}