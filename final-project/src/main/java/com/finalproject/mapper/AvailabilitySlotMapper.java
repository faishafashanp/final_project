package com.finalproject.mapper;

import com.finalproject.dto.availability.AvailabilitySlotResponse;
import com.finalproject.entity.AvailabilitySlotEntity;

public class AvailabilitySlotMapper {

    public static AvailabilitySlotResponse toResponse(AvailabilitySlotEntity slot) {

        return AvailabilitySlotResponse.builder()
                .slotId(slot.getId())
                .consultantId(slot.getConsultant().getId())
                .serviceId(slot.getService().getId())
                .date(slot.getDate())
                .startTime(slot.getStartTime())
                .endTime(slot.getEndTime())
                .isBooked(slot.getIsBooked())
                .build();
    }
}
