package com.gymflow.GymFlow.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.gymflow.GymFlow.dto.TrainerRequest;
import com.gymflow.GymFlow.dto.TrainerResponse;
import com.gymflow.GymFlow.service.TrainerService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/trainers")
@RequiredArgsConstructor
public class TrainerController {

    private final TrainerService trainerService;

    @PostMapping
    public TrainerResponse createTrainer(
            @RequestBody TrainerRequest request) {
        return trainerService.createTrainer(request);
    }

    @GetMapping
    public List<TrainerResponse> getAllTrainers() {
        return trainerService.getAllTrainers();
    }

    @GetMapping("/{id}")
    public TrainerResponse getTrainerById(@PathVariable Long id) {
        return trainerService.getTrainerById(id);
    }

    @PutMapping("/{id}")
    public TrainerResponse updateTrainer(
            @PathVariable Long id,
            @RequestBody TrainerRequest request) {
        return trainerService.updateTrainer(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteTrainer(@PathVariable Long id) {
        trainerService.deleteTrainer(id);
    }

    @GetMapping("/user/{userId}")
    public TrainerResponse getTrainerByUserId(
            @PathVariable Long userId) {
        return trainerService.getTrainerByUserId(userId);
    }

    @PatchMapping("/{id}/deactivate")
    public TrainerResponse deactivateTrainer(
            @PathVariable Long id) {
        return trainerService.deactivateTrainer(id);
    }
}