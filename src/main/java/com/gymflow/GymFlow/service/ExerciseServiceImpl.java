package com.gymflow.GymFlow.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gymflow.GymFlow.dto.ExerciseRequest;
import com.gymflow.GymFlow.dto.ExerciseResponse;
import com.gymflow.GymFlow.entity.Exercise;
import com.gymflow.GymFlow.enums.MuscleGroup;
import com.gymflow.GymFlow.enums.DifficultyLevel;
import com.gymflow.GymFlow.repository.ExerciseRepository;

@Service
public class ExerciseServiceImpl implements ExerciseService {

	@Autowired
    private ExerciseRepository exerciseRepository;
    
    private ExerciseResponse mapToResponse(Exercise exercise) {

        ExerciseResponse response = new ExerciseResponse();

        response.setId(exercise.getId());
        response.setName(exercise.getName());
        response.setDescription(exercise.getDescription());
        response.setMuscleGroup(exercise.getMuscleGroup());
        response.setDifficultyLevel(exercise.getDifficultyLevel());
        response.setEquipment(exercise.getEquipment());
        response.setActive(exercise.getActive());

        return response;
    }
    
    public ExerciseResponse createExercise(ExerciseRequest request) {
        if (exerciseRepository.existsByNameIgnoreCase(request.getName())) {
            throw new IllegalArgumentException("Exercise already exists");
        }

        Exercise exercise = new Exercise();
        exercise.setName(request.getName());
        exercise.setDescription(request.getDescription());
        exercise.setMuscleGroup(request.getMuscleGroup());
        exercise.setDifficultyLevel(request.getDifficultyLevel());
        exercise.setEquipment(request.getEquipment());

        exercise.setActive(request.getActive() != null
                ? request.getActive() : true);
        
        Exercise savedExercise = exerciseRepository.save(exercise);
        return mapToResponse(savedExercise);
    }
    
    public List<ExerciseResponse> getAllExercises() {

        return exerciseRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    
    
    public ExerciseResponse getExerciseById(Long id) {

        Exercise exercise = exerciseRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Exercise not found"));

        return mapToResponse(exercise);
    }
    
    public ExerciseResponse updateExercise(Long id, ExerciseRequest request) {

        Exercise exercise = exerciseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Exercise not found"));

        if (!exercise.getName().equalsIgnoreCase(request.getName())
                && exerciseRepository.existsByNameIgnoreCase(request.getName())) {
            throw new RuntimeException("Exercise already exists");
        }

        exercise.setName(request.getName());
        exercise.setDescription(request.getDescription());
        exercise.setMuscleGroup(request.getMuscleGroup());
        exercise.setDifficultyLevel(request.getDifficultyLevel());
        exercise.setEquipment(request.getEquipment());

        if (request.getActive() != null) {
            exercise.setActive(request.getActive());
        }

        Exercise updatedExercise = exerciseRepository.save(exercise);

        return mapToResponse(updatedExercise);
    }
    
    
    public void deleteExercise(Long id) {

        Exercise exercise = exerciseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Exercise not found"));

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
                .toList();
    }
    
    
    public List<ExerciseResponse> getExercisesByDifficultyLevel(
            DifficultyLevel difficultyLevel) {

        return exerciseRepository.findByDifficultyLevel(difficultyLevel)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    
    public List<ExerciseResponse> getActiveExercises() {

        return exerciseRepository.findByActiveTrue()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
}