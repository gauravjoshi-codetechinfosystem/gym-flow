package com.gymflow.GymFlow.dto;

import com.gymflow.GymFlow.enums.MuscleGroup;
import com.gymflow.GymFlow.enums.DifficultyLevel;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExerciseRequest {

    private String name;
    private String description;
    private MuscleGroup muscleGroup;
    private DifficultyLevel difficultyLevel;
    private String equipment;
    private boolean active;
}