package com.fitness.management.service;

import com.fitness.management.dto.WorkoutDetailRequest;
import com.fitness.management.dto.WorkoutRequest;
import com.fitness.management.dto.WorkoutResponse;
import com.fitness.management.exception.ResourceNotFoundException;
import com.fitness.management.model.User;
import com.fitness.management.model.WorkoutDetail;
import com.fitness.management.model.WorkoutLog;
import com.fitness.management.repository.WorkoutLogRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WorkoutService {

    private final WorkoutLogRepository workoutLogRepository;
    private final UserService userService;

    public WorkoutService(WorkoutLogRepository workoutLogRepository, UserService userService) {
        this.workoutLogRepository = workoutLogRepository;
        this.userService = userService;
    }

    @Transactional
    public WorkoutResponse create(WorkoutRequest request) {
        User user = userService.currentUser();
        WorkoutLog workoutLog = new WorkoutLog();
        applyRequest(workoutLog, request);
        workoutLog.setUser(user);
        return WorkoutResponse.from(workoutLogRepository.save(workoutLog));
    }

    @Transactional(readOnly = true)
    public List<WorkoutResponse> findAllForCurrentUser() {
        User user = userService.currentUser();
        return workoutLogRepository.findByUserIdOrderByDateDesc(user.getId()).stream()
                .map(WorkoutResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public WorkoutResponse findById(Long id) {
        return WorkoutResponse.from(findOwnedWorkout(id));
    }

    @Transactional
    public WorkoutResponse update(Long id, WorkoutRequest request) {
        WorkoutLog workoutLog = findOwnedWorkout(id);
        applyRequest(workoutLog, request);
        return WorkoutResponse.from(workoutLogRepository.save(workoutLog));
    }

    @Transactional
    public void delete(Long id) {
        WorkoutLog workoutLog = findOwnedWorkout(id);
        workoutLogRepository.delete(workoutLog);
    }

    private WorkoutLog findOwnedWorkout(Long id) {
        User user = userService.currentUser();
        return workoutLogRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Workout log not found"));
    }

    private void applyRequest(WorkoutLog workoutLog, WorkoutRequest request) {
        workoutLog.setDate(request.getDate());
        workoutLog.setType(request.getType());
        workoutLog.setExercises(request.getExercises().stream()
                .map(this::toDetail)
                .toList());
    }

    private WorkoutDetail toDetail(WorkoutDetailRequest request) {
        WorkoutDetail detail = new WorkoutDetail();
        detail.setName(request.getName());
        detail.setSets(request.getSets());
        detail.setReps(request.getReps());
        detail.setWeight(request.getWeight());
        return detail;
    }
}
