package com.cl.gym.dto;

import com.cl.gym.entities.Workout;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkoutDTO {
    private Long id;
    @NotNull @Positive private Long memberId;
    @NotNull @Positive private Long trainerId;
    @NotBlank @Size(max = 100) private String name;
    @NotNull private LocalDate workoutDate;
    @NotNull @Min(1) @Max(480) private Integer durationMinutes;
    @Size(max = 500) private String notes;

    public static WorkoutDTO convertToDTO(Workout e) {
        return WorkoutDTO.builder()
                .id(e.getId())
                .memberId(e.getMember().getId())
                .trainerId(e.getTrainer().getId())
                .name(e.getName())
                .workoutDate(e.getWorkoutDate())
                .durationMinutes(e.getDurationMinutes())
                .notes(e.getNotes())
                .build();
    }

    public static List<WorkoutDTO> convertToDTO(List<Workout> entities) {
        List<WorkoutDTO> dtos = new ArrayList<>();
        for (Workout entity : entities) {
            dtos.add(convertToDTO(entity));
        }
        return dtos;
    }
}
