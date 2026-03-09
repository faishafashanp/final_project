package com.finalproject.controller;

import com.finalproject.dto.auth.LoginRequest;
import com.finalproject.dto.auth.LoginResponse;
import com.finalproject.dto.auth.RegisterConsultantRequest;
import com.finalproject.dto.auth.RegisterCustomerRequest;
import com.finalproject.service.auth.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register/customer")
    public void registerCustomer(@RequestBody RegisterCustomerRequest request) {
        authService.registerCustomer(request);
    }

    @PostMapping("/register/consultant")
    public void registerConsultant(@RequestBody RegisterConsultantRequest request) {
        authService.registerConsultant(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @PostMapping("/logout")
    public void logout(@RequestHeader("Authorization") String header) {

        String token = header.substring(7);

        authService.logout(token);
    }
}
