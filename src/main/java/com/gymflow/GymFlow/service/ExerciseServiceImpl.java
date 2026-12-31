package com.gymflow.GymFlow.service;

import java.util.List;

import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gymflow.GymFlow.dto.ExerciseRequest;
import com.gymflow.GymFlow.dto.ExerciseResponse;
import com.gymflow.GymFlow.entity.Exercise;
import com.gymflow.GymFlow.enums.MuscleGroup;
import com.gymflow.GymFlow.enums.DifficultyLevel;
import com.gymflow.GymFlow.repository.ExerciseRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ExerciseServiceImpl implements ExerciseService {

    private final ExerciseRepository exerciseRepository;

    public ExerciseResponse createExercise(ExerciseRequest request) {

        Exercise exercise = new Exercise();
        exercise.setName(request.getName());
        exercise.setDescription(request.getDescription());
        exercise.setMuscleGroup(request.getMuscleGroup());
        exercise.setDifficultyLevel(request.getDifficultyLevel());
        exercise.setEquipment(request.getEquipment());
        exercise.setActive(request.isActive());

        Exercise savedExercise = exerciseRepository.save(exercise);

        return mapToResponse(savedExercise);
    }

    public List<ExerciseResponse> getAllExercises() {

        return exerciseRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public ExerciseResponse getExerciseById(Long id) {

        Exercise exercise = exerciseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Exercise not found with id: " + id));

        return mapToResponse(exercise);
    }

    public ExerciseResponse updateExercise(
            Long id, ExerciseRequest request) {

        Exercise exercise = exerciseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Exercise not found with id: " + id));

        exercise.setName(request.getName());
        exercise.setDescription(request.getDescription());
        exercise.setMuscleGroup(request.getMuscleGroup());
        exercise.setDifficultyLevel(request.getDifficultyLevel());
        exercise.setEquipment(request.getEquipment());
        exercise.setActive(request.isActive());

        Exercise updatedExercise = exerciseRepository.save(exercise);

        return mapToResponse(updatedExercise);
    }

    public void deleteExercise(Long id) {

        Exercise exercise = exerciseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Exercise not found with id: " + id));

        exerciseRepository.delete(exercise);
    }

    public ExerciseResponse deactivateExercise(Long id) {

        Exercise exercise = exerciseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Exercise not found"));

        exercise.setActive(false);

        Exercise updatedExercise = exerciseRepository.save(exercise);

        return mapToResponse(updatedExercise);
    }
    
    public List<ExerciseResponse> getExercisesByMuscleGroup(
            MuscleGroup muscleGroup) {

        return exerciseRepository.findByMuscleGroup(muscleGroup)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<ExerciseResponse> getExercisesByDifficulty(
            DifficultyLevel difficultyLevel) {

        return exerciseRepository.findByDifficultyLevel(difficultyLevel)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    private ExerciseResponse mapToResponse(Exercise exercise) {

        ExerciseResponse response = new ExerciseResponse();

        response.setId(exercise.getId());
        response.setName(exercise.getName());
        response.setDescription(exercise.getDescription());
        response.setMuscleGroup(exercise.getMuscleGroup());
        response.setDifficultyLevel(exercise.getDifficultyLevel());
        response.setEquipment(exercise.getEquipment());
        response.setActive(exercise.isActive());

        return response;
    }
}