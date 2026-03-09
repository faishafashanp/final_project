package com.finalproject.dto.booking;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateBookingRequest {

    private Long consultantId;
    private Long serviceId;
    private Long slotId;
    private String notes;

}
