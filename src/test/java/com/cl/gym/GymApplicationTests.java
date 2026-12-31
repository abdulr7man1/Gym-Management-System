package com.cl.gym;

import com.cl.gym.dto.*;
import com.cl.gym.services.*;
import com.cl.gym.exceptions.BusinessException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class GymApplicationTests {
    @Autowired TrainerService trainers;
    @Autowired MemberService members;
    @Autowired SubscriptionService subscriptions;
    @Autowired WorkoutService workouts;

    @Test
    void createMemberAssignTrainerSubscribeAndScheduleWorkout() {
        TrainerDTO trainer = trainers.add(new TrainerDTO(null, "Ali", "90000000", "Strength"));
        MemberDTO member = members.add(new MemberDTO(null, "Omar", "omar@example.com", "91111111", null));
        assertEquals(trainer.getId(), members.assignTrainer(member.getId(), trainer.getId()).getTrainerId());
        LocalDate today = LocalDate.now();
        SubscriptionDTO sub = subscriptions.add(new SubscriptionDTO(null, member.getId(),
                today, today.plusDays(30), new BigDecimal("20.00"), null));
        assertTrue(sub.getActive());
        assertEquals(1, subscriptions.getByMember(member.getId()).size());
        assertThrows(BusinessException.class, () -> subscriptions.add(new SubscriptionDTO(null,
                member.getId(), today.plusDays(10), today.plusDays(40), BigDecimal.TEN, null)));
        WorkoutDTO workout = workouts.add(new WorkoutDTO(null, member.getId(), trainer.getId(),
                "Upper body", today, 45, "Warm up first"));
        assertNotNull(workout.getId());
        assertEquals(workout.getId(), workouts.getByMember(member.getId()).getFirst().getId());
    }
}
