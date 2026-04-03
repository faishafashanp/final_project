package com.finalproject.controller;

import com.finalproject.dto.WebResponse;
import com.finalproject.dto.service.ServiceResponse;
import com.finalproject.service.service.ServiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/services")
public class ServiceController {

    private final ServiceService serviceService;

    @GetMapping
    public WebResponse<List<ServiceResponse>> getAllServices() {

        List<ServiceResponse> services = serviceService.getAllServices();

        return WebResponse.<List<ServiceResponse>>builder()
                .status("success")
                .message("Successfully fetched all services")
                .data(services)
                .build();
    }
}