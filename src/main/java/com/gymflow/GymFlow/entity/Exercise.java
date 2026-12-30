package com.gymflow.GymFlow.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import com.gymflow.GymFlow.enums.MuscleGroup;
import com.gymflow.GymFlow.enums.DifficultyLevel;

@Entity
@Table(name = "exercises")
@Getter
@Setter
public class Exercise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;

    @Enumerated(EnumType.STRING)
    private MuscleGroup muscleGroup;

    @Enumerated(EnumType.STRING)
    private DifficultyLevel difficultyLevel;

    private String equipment;

    private Boolean active = true;
}