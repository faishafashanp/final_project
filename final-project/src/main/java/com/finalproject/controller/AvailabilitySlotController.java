package com.finalproject.controller;

import com.finalproject.dto.availability.AvailabilitySlotResponse;
import com.finalproject.dto.availability.CreateAvailabilitySlotRequest;
import com.finalproject.service.availability.AvailabilitySlotService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/availability")
public class AvailabilitySlotController {
    private final AvailabilitySlotService availabilityService;

    @PostMapping("/{consultantId}")
    public AvailabilitySlotResponse createSlot(
            @PathVariable Long consultantId,
            @RequestBody CreateAvailabilitySlotRequest request) {

        return availabilityService.createSlot(request, consultantId);
    }

    @GetMapping("/{consultantId}")
    public List<AvailabilitySlotResponse> getSlots(@PathVariable Long consultantId) {
        return availabilityService.getConsultantSlots(consultantId);
    }
}
