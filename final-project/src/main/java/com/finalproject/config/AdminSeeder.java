package com.finalproject.config;

import com.finalproject.entity.UserEntity;
import com.finalproject.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AdminSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        if(userRepository.findByEmail("admin@system.com").isEmpty()){

            UserEntity admin = UserEntity.builder()
                    .name("Super Admin")
                    .email("admin@system.com")
                    .password(passwordEncoder.encode("super_rahasia123"))
                    .role(UserEntity.Role.ADMIN)
                    .build();

            userRepository.save(admin);
        }
    }
}