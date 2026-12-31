package com.gymflow.GymFlow.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WorkoutPlanResponse {

    private Long id;

    private String planName;
    private String description;

    private Long memberId;
    private String memberName;

    private Long trainerId;
    private String trainerName;

    private LocalDate startDate;
    private LocalDate endDate;

    private boolean active;

    private List<WorkoutExerciseResponse> exercises;

}