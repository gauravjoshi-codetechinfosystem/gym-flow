package com.gymflow.GymFlow.service;

import java.util.List;

import com.gymflow.GymFlow.dto.TrainerRequest;
import com.gymflow.GymFlow.dto.TrainerResponse;

public interface TrainerService {

    TrainerResponse createTrainer(TrainerRequest request);
    List<TrainerResponse> getAllTrainers();
    TrainerResponse getTrainerById(Long id);
    TrainerResponse updateTrainer(Long id, TrainerRequest request);
    void deleteTrainer(Long id);
    TrainerResponse getTrainerByUserId(Long userId);
    TrainerResponse deactivateTrainer(Long id);
}