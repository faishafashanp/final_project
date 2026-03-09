package com.finalproject.dto.auth;

import java.math.BigDecimal;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterConsultantRequest {

    private String name;
    private String email;
    private String password;
    private String experienceLevel;
    private BigDecimal hourlyRate;
}
