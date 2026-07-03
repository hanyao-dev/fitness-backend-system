package com.fitness.management.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class WorkoutRequest {

    @NotNull
    private LocalDate date;

    @NotBlank
    @Size(max = 50)
    private String type;

    @Valid
    @NotEmpty
    private List<WorkoutDetailRequest> exercises = new ArrayList<>();

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<WorkoutDetailRequest> getExercises() {
        return exercises;
    }

    public void setExercises(List<WorkoutDetailRequest> exercises) {
        this.exercises = exercises;
    }
}
