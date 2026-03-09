package com.finalproject.controller;

import com.finalproject.dto.consultant.ConsultantResponse;
import com.finalproject.service.consultant.ConsultantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/consultants")
public class ConsultantController {

    private final ConsultantService consultantService;

    @GetMapping
    public List<ConsultantResponse> getConsultants(
            @RequestParam String experienceLevel,
            @RequestParam Long serviceId) {

        return consultantService.getConsultants(serviceId, experienceLevel);
    }
}
