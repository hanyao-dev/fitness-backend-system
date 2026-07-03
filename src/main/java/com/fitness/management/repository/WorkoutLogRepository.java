package com.fitness.management.repository;

import com.fitness.management.model.WorkoutLog;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkoutLogRepository extends JpaRepository<WorkoutLog, Long> {

    List<WorkoutLog> findByUserIdOrderByDateDesc(Long userId);

    Optional<WorkoutLog> findByIdAndUserId(Long id, Long userId);
}
