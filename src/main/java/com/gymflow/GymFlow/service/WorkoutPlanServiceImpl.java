package com.gymflow.GymFlow.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gymflow.GymFlow.dto.*;
import com.gymflow.GymFlow.entity.Exercise;
import com.gymflow.GymFlow.entity.Member;
import com.gymflow.GymFlow.entity.Trainer;
import com.gymflow.GymFlow.entity.WorkoutExercise;
import com.gymflow.GymFlow.entity.WorkoutPlan;
import com.gymflow.GymFlow.exception.MemberNotFoundException;
import com.gymflow.GymFlow.repository.ExerciseRepository;
import com.gymflow.GymFlow.repository.MemberRepository;
import com.gymflow.GymFlow.repository.TrainerRepository;
import com.gymflow.GymFlow.repository.WorkoutExerciseRepository;
import com.gymflow.GymFlow.repository.WorkoutPlanRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class WorkoutPlanServiceImpl implements WorkoutPlanService {

    private final WorkoutPlanRepository workoutPlanRepository;
    private final WorkoutExerciseRepository workoutExerciseRepository;
    private final MemberRepository memberRepository;
    private final TrainerRepository trainerRepository;
    private final ExerciseRepository exerciseRepository;

    private void validateMemberAndTrainer(Member member, Trainer trainer) {

        if (member.getUser().getId().equals(trainer.getUser().getId())) {
            throw new IllegalArgumentException(
                "Trainer cannot assign a workout plan to himself"
            );
        }
    }
    private void saveExercises(
            WorkoutPlan plan,
            List<WorkoutExerciseRequest> requests) {

        if (requests == null || requests.isEmpty()) {
            throw new IllegalArgumentException(
                    "At least one exercise is required");
        }

        for (WorkoutExerciseRequest request : requests) {

            Exercise exercise = exerciseRepository
                    .findById(request.getExerciseId())
                    .orElseThrow(() ->
                            new IllegalArgumentException("Exercise not found"));

            WorkoutExercise workoutExercise = new WorkoutExercise();

            workoutExercise.setWorkoutPlan(plan);
            workoutExercise.setExercise(exercise);
            workoutExercise.setSets(request.getSets());
            workoutExercise.setReps(request.getReps());
            workoutExercise.setRestTimeSeconds(
                    request.getRestTimeSeconds());

            workoutExerciseRepository.save(workoutExercise);
        }
    }
    
    @Transactional
    public WorkoutPlanResponse createWorkoutPlan(WorkoutPlanRequest request) {

        Member member = memberRepository.findById(request.getMemberId())
                .orElseThrow(() -> new MemberNotFoundException("Member not found"));

        Trainer trainer = trainerRepository.findById(request.getTrainerId())
                .orElseThrow(() -> new IllegalArgumentException("Trainer not found"));

        
        validateMemberAndTrainer(member, trainer);
        
        WorkoutPlan plan = new WorkoutPlan();

        plan.setPlanName(request.getPlanName());
        plan.setDescription(request.getDescription());
        plan.setMember(member);
        plan.setTrainer(trainer);
        plan.setStartDate(request.getStartDate());
        plan.setEndDate(request.getEndDate());
        plan.setActive(request.isActive());
        
        WorkoutPlan savedPlan = workoutPlanRepository.save(plan);

        saveExercises(savedPlan, request.getExercises());

        return mapToResponse(savedPlan);
    }

  

    public List<WorkoutPlanResponse> getAllWorkoutPlans() {

        return workoutPlanRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public WorkoutPlanResponse getWorkoutPlanById(Long id) {

        WorkoutPlan plan = workoutPlanRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Workout plan not found"));

        return mapToResponse(plan);
    }

    @Transactional
    public WorkoutPlanResponse updateWorkoutPlan(
            Long id, WorkoutPlanRequest request) {

        WorkoutPlan plan = workoutPlanRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Workout plan not found"));

        Member member = memberRepository.findById(request.getMemberId())
                .orElseThrow(() -> new MemberNotFoundException("Member not found"));

        Trainer trainer = trainerRepository.findById(request.getTrainerId())
                .orElseThrow(() -> new IllegalArgumentException("Trainer not found"));

        validateMemberAndTrainer(member, trainer);

        plan.setPlanName(request.getPlanName());
        plan.setDescription(request.getDescription());
        plan.setMember(member);
        plan.setTrainer(trainer);
        plan.setStartDate(request.getStartDate());
        plan.setEndDate(request.getEndDate());
        plan.setActive(request.isActive());
        
        workoutExerciseRepository.deleteByWorkoutPlan_Id(id);

        WorkoutPlan updatedPlan = workoutPlanRepository.save(plan);

        saveExercises(updatedPlan, request.getExercises());

        return mapToResponse(updatedPlan);
    }

    public void deleteWorkoutPlan(Long id) {

        WorkoutPlan plan = workoutPlanRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Workout plan not found"));

        workoutExerciseRepository.deleteByWorkoutPlan_Id(id);

        workoutPlanRepository.delete(plan);
    }

    public List<WorkoutPlanResponse> getWorkoutPlansByMemberId(Long memberId) {

        return workoutPlanRepository.findByMember_Id(memberId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    

    public List<WorkoutPlanResponse> getWorkoutPlansByTrainerId(Long trainerId) {

        return workoutPlanRepository.findByTrainer_Id(trainerId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<WorkoutPlanResponse> getWorkoutPlansByStatus(boolean active) {

        return workoutPlanRepository.findByActive(active)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private WorkoutPlanResponse mapToResponse(WorkoutPlan plan) {

        WorkoutPlanResponse response = new WorkoutPlanResponse();

        response.setId(plan.getId());
        response.setPlanName(plan.getPlanName());
        response.setDescription(plan.getDescription());

        response.setMemberId(plan.getMember().getId());
        response.setMemberName(plan.getMember().getUser().getName());

        response.setTrainerId(plan.getTrainer().getId());
        response.setTrainerName(plan.getTrainer().getUser().getName());
        response.setStartDate(plan.getStartDate());
        response.setEndDate(plan.getEndDate());
        response.setActive(plan.isActive());

        List<WorkoutExerciseResponse> exercises = new ArrayList<>();

        List<WorkoutExercise> workoutExercises =
                workoutExerciseRepository.findByWorkoutPlan_Id(plan.getId());

        for (WorkoutExercise workoutExercise : workoutExercises) {

            WorkoutExerciseResponse exerciseResponse =
                    new WorkoutExerciseResponse();

            exerciseResponse.setId(workoutExercise.getId());

            exerciseResponse.setExerciseId(
                    workoutExercise.getExercise().getId());

            exerciseResponse.setExerciseName(
                    workoutExercise.getExercise().getName());

            exerciseResponse.setSets(workoutExercise.getSets());
            exerciseResponse.setReps(workoutExercise.getReps());

            exerciseResponse.setRestTimeSeconds(
                    workoutExercise.getRestTimeSeconds());

            exercises.add(exerciseResponse);
        }

        response.setExercises(exercises);

        return response;
    }
}