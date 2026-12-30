package com.gymflow.GymFlow.dto;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TrainerResponse {

    private Long id;
    private Long userId;
    private String name;
    private String email;
    private String phone;
    private String specialization;
    private Integer experience;
    private Double salary;
    private Boolean active;
    private LocalDate joiningDate;
}