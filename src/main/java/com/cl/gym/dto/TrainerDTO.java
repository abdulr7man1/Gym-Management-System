package com.cl.gym.dto;

import com.cl.gym.entities.Trainer;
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
public class TrainerDTO {
    private Long id;
    @NotBlank @Size(max = 100) private String name;
    @NotBlank @Size(max = 30) private String phone;
    @NotBlank @Size(max = 100) private String specialization;

    public static TrainerDTO convertToDTO(Trainer e) {
        return TrainerDTO.builder()
                .id(e.getId())
                .name(e.getName())
                .phone(e.getPhone())
                .specialization(e.getSpecialization())
                .build();
    }

    public static List<TrainerDTO> convertToDTO(List<Trainer> entities) {
        List<TrainerDTO> dtos = new ArrayList<>();
        for (Trainer entity : entities) {
            dtos.add(convertToDTO(entity));
        }
        return dtos;
    }
}
