package com.gymflow.GymFlow.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WorkoutExerciseRequest {

    private Long exerciseId;
    private int sets;
    private int reps;
    private int restTimeSeconds;
}