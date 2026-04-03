package com.finalproject.controller;

import com.finalproject.dto.WebResponse;
import com.finalproject.dto.auth.LoginRequest;
import com.finalproject.dto.auth.LoginResponse;
import com.finalproject.dto.auth.RegisterConsultantRequest;
import com.finalproject.dto.auth.RegisterCustomerRequest;
import com.finalproject.service.auth.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register/customer")
    @ResponseStatus(HttpStatus.CREATED)
    public WebResponse<String> registerCustomer(@RequestBody RegisterCustomerRequest request) {
        authService.registerCustomer(request);
        return WebResponse.<String>builder()
                .status("success")
                .message("Customer registered successfully")
                .data("OK")
                .build();
    }

    @PostMapping("/register/consultant")
    @ResponseStatus(HttpStatus.CREATED)
    public WebResponse<String> registerConsultant(@RequestBody RegisterConsultantRequest request) {
        authService.registerConsultant(request);
        return WebResponse.<String>builder()
                .status("success")
                .message("Consultant registered successfully")
                .data("OK")
                .build();
    }

    @PostMapping("/login")
    public WebResponse<LoginResponse> login(@RequestBody LoginRequest request) {
        LoginResponse response = authService.login(request);
        return WebResponse.<LoginResponse>builder()
                .status("success")
                .message("Login successful")
                .data(response)
                .build();
    }

    @PostMapping("/logout")
    public WebResponse<String> logout(@RequestHeader("Authorization") String header) {
        // Mengambil token setelah kata "Bearer "
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            authService.logout(token);
        }

        return WebResponse.<String>builder()
                .status("success")
                .message("Logout successful")
                .build();
    }
}
