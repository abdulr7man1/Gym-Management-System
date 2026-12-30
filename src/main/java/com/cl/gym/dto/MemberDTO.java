package com.cl.gym.dto;

import com.cl.gym.entities.Member;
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
public class MemberDTO {
    private Long id;
    @NotBlank @Size(max = 100) private String name;
    @NotBlank @Email @Size(max = 150) private String email;
    @NotBlank @Size(max = 30) private String phone;
    @Positive private Long trainerId;

    public static MemberDTO convertToDTO(Member e) {
        return MemberDTO.builder()
                .id(e.getId())
                .name(e.getName())
                .email(e.getEmail())
                .phone(e.getPhone())
                .trainerId(e.getTrainer() == null ? null : e.getTrainer().getId())
                .build();
    }

    public static List<MemberDTO> convertToDTO(List<Member> entities) {
        List<MemberDTO> dtos = new ArrayList<>();
        for (Member entity : entities) {
            dtos.add(convertToDTO(entity));
        }
        return dtos;
    }
}
