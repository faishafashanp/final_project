package com.finalproject.service.availability;

import com.finalproject.dto.availability.AvailabilitySlotResponse;
import com.finalproject.dto.availability.CreateAvailabilitySlotRequest;

import java.util.List;

public interface AvailabilitySlotService {

    AvailabilitySlotResponse createSlot(CreateAvailabilitySlotRequest request, Long consultantId);

    List<AvailabilitySlotResponse> getConsultantSlots(Long consultantId);
}
