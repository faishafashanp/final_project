package com.finalproject.dto.auth;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegisterCustomerRequest {

    private String name;
    private String email;
    private String password;
}
