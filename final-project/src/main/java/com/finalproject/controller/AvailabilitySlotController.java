package com.finalproject.controller;

import com.finalproject.dto.WebResponse;
import com.finalproject.dto.availability.AvailabilitySlotResponse;
import com.finalproject.dto.availability.CreateAvailabilitySlotRequest;
import com.finalproject.service.availability.AvailabilitySlotService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/availability")
public class AvailabilitySlotController {
    private final AvailabilitySlotService availabilityService;

    @PostMapping("/{consultantId}")
    @ResponseStatus(HttpStatus.CREATED)
    public WebResponse<AvailabilitySlotResponse> createSlot(
            @PathVariable Long consultantId,
            @RequestBody CreateAvailabilitySlotRequest request) {

        AvailabilitySlotResponse response = availabilityService.createSlot(request, consultantId);

        return WebResponse.<AvailabilitySlotResponse>builder()
                .status("success")
                .message("Availability slot created successfully")
                .data(response)
                .build();
    }

    @GetMapping("/{consultantId}")
    public WebResponse<List<AvailabilitySlotResponse>> getSlots(@PathVariable Long consultantId) {

        List<AvailabilitySlotResponse> slots = availabilityService.getConsultantSlots(consultantId);

        return WebResponse.<List<AvailabilitySlotResponse>>builder()
                .status("success")
                .message("Successfully fetched slots for consultant " + consultantId)
                .data(slots)
                .build();
    }
}
