package com.gymflow.GymFlow.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "trainers")
@Getter
@Setter
public class Trainer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    private String specialization;

    private Integer experience;

    private Double salary;

    private Boolean active = true;

    private LocalDate joiningDate;

    @PrePersist
    public void prePersist() {
        joiningDate = LocalDate.now();
    }
}