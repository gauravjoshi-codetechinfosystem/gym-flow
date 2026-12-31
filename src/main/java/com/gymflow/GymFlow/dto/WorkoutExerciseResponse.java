package com.gymflow.GymFlow.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WorkoutExerciseResponse {

    private Long id;
    private Long exerciseId;
    private String exerciseName;
    private int sets;
    private int reps;
    private int restTimeSeconds;
}