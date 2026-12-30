package com.cl.gym.dto;

import com.cl.gym.entities.Subscription;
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
public class SubscriptionDTO {
    private Long id;
    @NotNull @Positive private Long memberId;
    @NotNull private LocalDate startDate;
    @NotNull private LocalDate endDate;
    @NotNull @Positive @Digits(integer = 8, fraction = 2) private BigDecimal amount;
    private Boolean active;

    public static SubscriptionDTO convertToDTO(Subscription e) {
        LocalDate today = LocalDate.now();
        return SubscriptionDTO.builder()
                .id(e.getId())
                .memberId(e.getMember().getId())
                .startDate(e.getStartDate())
                .endDate(e.getEndDate())
                .amount(e.getAmount())
                .active(!today.isBefore(e.getStartDate()) && !today.isAfter(e.getEndDate()))
                .build();
    }

    public static List<SubscriptionDTO> convertToDTO(List<Subscription> entities) {
        List<SubscriptionDTO> dtos = new ArrayList<>();
        for (Subscription entity : entities) {
            dtos.add(convertToDTO(entity));
        }
        return dtos;
    }
}
