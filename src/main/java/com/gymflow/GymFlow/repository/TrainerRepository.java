package com.gymflow.GymFlow.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gymflow.GymFlow.entity.Trainer;

@Repository
public interface TrainerRepository extends JpaRepository<Trainer, Long> {

    Optional<Trainer> findByUser_Id(Long userId);

    boolean existsByUser_Id(Long userId);
}