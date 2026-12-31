package com.gymflow.GymFlow.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WorkoutPlanRequest {

    private String planName;
    private String description;
    private Long memberId;
    private Long trainerId;
    private LocalDate startDate;
    private LocalDate endDate;
    private boolean active;

    private List<WorkoutExerciseRequest> exercises;
}