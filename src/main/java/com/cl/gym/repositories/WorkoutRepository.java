package com.cl.gym.repositories;

import com.cl.gym.entities.Workout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.time.LocalDate;

public interface WorkoutRepository extends JpaRepository<Workout, Long> {
    List<Workout> findByMemberId(Long memberId);
    List<Workout> findByTrainerId(Long trainerId);
}
