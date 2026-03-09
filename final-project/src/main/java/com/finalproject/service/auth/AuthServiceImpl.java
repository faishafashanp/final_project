package com.finalproject.service.auth;

import com.finalproject.dto.auth.LoginRequest;
import com.finalproject.dto.auth.LoginResponse;
import com.finalproject.dto.auth.RegisterConsultantRequest;
import com.finalproject.dto.auth.RegisterCustomerRequest;
import com.finalproject.entity.ConsultantEntity;
import com.finalproject.entity.UserEntity;
import com.finalproject.repository.ConsultantRepository;
import com.finalproject.repository.UserRepository;
import com.finalproject.security.JwtService;
import com.finalproject.security.TokenBlackListService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final ConsultantRepository consultantRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final TokenBlackListService tokenBlacklistService;

    @Override
    public void registerCustomer(RegisterCustomerRequest request) {

        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new RuntimeException("Email already registered");
        }

        UserEntity user = UserEntity.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(UserEntity.Role.CUSTOMER)
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(user);
    }

    @Override
    public void registerConsultant(RegisterConsultantRequest request) {

        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new RuntimeException("Email already registered");
        }

        UserEntity user = UserEntity.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(UserEntity.Role.CONSULTANT)
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(user);

        ConsultantEntity consultant = ConsultantEntity.builder()
                .user(user)
                .experienceLevel(
                        ConsultantEntity.ExperienceLevel.valueOf(request.getExperienceLevel()))
                .hourlyRate(request.getHourlyRate())
                .isActive(true)
                .build();

        consultantRepository.save(consultant);
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        UserEntity user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }

        String token = jwtService.generateToken(user.getId(), user.getRole().name());

        return LoginResponse.builder()
                .userId(user.getId())
                .role(user.getRole().name())
                .accessToken(token)
                .build();
    }

    @Override
    public void logout(String token) {

        long expiration = jwtService.getRemainingExpiration(token);

        tokenBlacklistService.blacklistToken(token, expiration);
    }

}
