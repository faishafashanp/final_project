package com.finalproject.dto.availability;

import java.time.LocalDate;
import java.time.LocalTime;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateAvailabilitySlotRequest {

    private Long serviceId;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
}
