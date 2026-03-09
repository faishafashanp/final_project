package com.finalproject.dto.service;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceResponse {

    private Long serviceId;
    private String name;
    private String description;
    private Integer durationMinutes;
    private Boolean isActive;

}
