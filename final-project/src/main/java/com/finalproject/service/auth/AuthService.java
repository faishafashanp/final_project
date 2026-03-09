package com.finalproject.service.auth;

import com.finalproject.dto.auth.LoginRequest;
import com.finalproject.dto.auth.LoginResponse;
import com.finalproject.dto.auth.RegisterConsultantRequest;
import com.finalproject.dto.auth.RegisterCustomerRequest;

public interface AuthService {

    void registerCustomer(RegisterCustomerRequest request);

    void registerConsultant(RegisterConsultantRequest request);

    void logout(String token);

    LoginResponse login(LoginRequest request);

}
