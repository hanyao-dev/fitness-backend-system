package com.fitness.management.dto;

import com.fitness.management.model.WorkoutDetail;
import java.math.BigDecimal;

public class WorkoutDetailResponse {

    private Long id;
    private String name;
    private Integer sets;
    private Integer reps;
    private BigDecimal weight;

    public WorkoutDetailResponse(Long id, String name, Integer sets, Integer reps, BigDecimal weight) {
        this.id = id;
        this.name = name;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
    }

    public static WorkoutDetailResponse from(WorkoutDetail detail) {
        return new WorkoutDetailResponse(
                detail.getId(),
                detail.getName(),
                detail.getSets(),
                detail.getReps(),
                detail.getWeight()
        );
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Integer getSets() {
        return sets;
    }

    public Integer getReps() {
        return reps;
    }

    public BigDecimal getWeight() {
        return weight;
    }
}
