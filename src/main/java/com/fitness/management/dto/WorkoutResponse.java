package com.fitness.management.dto;

import com.fitness.management.model.WorkoutLog;
import java.time.LocalDate;
import java.util.List;

public class WorkoutResponse {

    private Long id;
    private LocalDate date;
    private String type;
    private List<WorkoutDetailResponse> exercises;

    public WorkoutResponse(Long id, LocalDate date, String type, List<WorkoutDetailResponse> exercises) {
        this.id = id;
        this.date = date;
        this.type = type;
        this.exercises = exercises;
    }

    public static WorkoutResponse from(WorkoutLog workoutLog) {
        return new WorkoutResponse(
                workoutLog.getId(),
                workoutLog.getDate(),
                workoutLog.getType(),
                workoutLog.getExercises().stream()
                        .map(WorkoutDetailResponse::from)
                        .toList()
        );
    }

    public Long getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getType() {
        return type;
    }

    public List<WorkoutDetailResponse> getExercises() {
        return exercises;
    }
}
