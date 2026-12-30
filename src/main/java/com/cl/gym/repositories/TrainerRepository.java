package com.cl.gym.repositories;

import com.cl.gym.entities.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.time.LocalDate;

public interface TrainerRepository extends JpaRepository<Trainer, Long> {
}
