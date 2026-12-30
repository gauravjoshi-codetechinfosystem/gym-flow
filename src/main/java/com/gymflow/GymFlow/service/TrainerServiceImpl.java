package com.gymflow.GymFlow.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.gymflow.GymFlow.dto.TrainerRequest;
import com.gymflow.GymFlow.dto.TrainerResponse;
import com.gymflow.GymFlow.entity.Trainer;
import com.gymflow.GymFlow.entity.User;
import com.gymflow.GymFlow.exception.UserNotFoundException;
import com.gymflow.GymFlow.repository.TrainerRepository;
import com.gymflow.GymFlow.repository.UserRepository;
import com.gymflow.GymFlow.service.TrainerService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TrainerServiceImpl implements TrainerService {

    private final TrainerRepository trainerRepository;
    private final UserRepository userRepository;
    
    private TrainerResponse mapToResponse(Trainer trainer) {

        TrainerResponse response = new TrainerResponse();

        response.setId(trainer.getId());
        response.setUserId(trainer.getUser().getId());
        response.setName(trainer.getUser().getName());
        response.setEmail(trainer.getUser().getEmail());
        response.setPhone(trainer.getUser().getPhone());
        response.setSpecialization(trainer.getSpecialization());
        response.setExperience(trainer.getExperience());
        response.setSalary(trainer.getSalary());
        response.setActive(trainer.getActive());
        response.setJoiningDate(trainer.getJoiningDate());

        return response;
    }
    
    public TrainerResponse createTrainer(TrainerRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        if (trainerRepository.existsByUser_Id(request.getUserId())) {
            throw new IllegalArgumentException("Trainer already exists");
        }
        Trainer trainer = new Trainer();
        trainer.setUser(user);
        trainer.setSpecialization(request.getSpecialization());
        trainer.setExperience(request.getExperience());
        trainer.setSalary(request.getSalary());
        trainer.setActive(request.getActive() != null
                ? request.getActive() : true);
        
        Trainer savedTrainer = trainerRepository.save(trainer);

        return mapToResponse(savedTrainer);
    }

    public List<TrainerResponse> getAllTrainers() {
        return trainerRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    
    public TrainerResponse updateTrainer(Long id, TrainerRequest request) {
        Trainer trainer = trainerRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Trainer not found"));

        trainer.setSpecialization(request.getSpecialization());
        trainer.setExperience(request.getExperience());
        trainer.setSalary(request.getSalary());
        if (request.getActive() != null) {
            trainer.setActive(request.getActive());
        }

        Trainer updatedTrainer = trainerRepository.save(trainer);

        return mapToResponse(updatedTrainer);
    }
    
    public void deleteTrainer(Long id ) {
    	Trainer trainer = trainerRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Trainer not found"));
    	trainerRepository.delete(trainer);
    }
    
    public TrainerResponse deactiveTrainer(Long id) {
    	Trainer trainer = trainerRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Trainer not found"));
    	
    	trainer.setActive(false);
    	Trainer updated = trainerRepository.save(trainer);
    	return mapToResponse(updated);
    }
    
    public TrainerResponse getTrainerByUserId(Long userId ) {
    	Trainer trainer = trainerRepository.findByUser_Id(userId).orElseThrow(()->new IllegalArgumentException("Trainer not found"));
    	return mapToResponse(trainer);
    }	
}