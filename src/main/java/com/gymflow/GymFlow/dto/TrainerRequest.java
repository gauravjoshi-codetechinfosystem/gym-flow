package com.gymflow.GymFlow.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TrainerRequest {

    private Long userId;
    private String specialization;
    private Integer experience;
    private Double salary;
    private Boolean active;
}