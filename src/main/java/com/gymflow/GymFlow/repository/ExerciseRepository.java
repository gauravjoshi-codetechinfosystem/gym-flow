package com.gymflow.GymFlow.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gymflow.GymFlow.enums.MuscleGroup;
import com.gymflow.GymFlow.entity.Exercise;

import com.gymflow.GymFlow.enums.DifficultyLevel;

@Repository
public interface ExerciseRepository extends JpaRepository<Exercise, Long> {

    List<Exercise> findByMuscleGroup(MuscleGroup muscleGroup);

    List<Exercise> findByDifficultyLevel(DifficultyLevel difficultyLevel);

    List<Exercise> findByActiveTrue();

    boolean existsByNameIgnoreCase(String name);
}