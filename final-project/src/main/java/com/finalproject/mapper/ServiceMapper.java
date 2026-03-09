package com.finalproject.mapper;

import com.finalproject.dto.service.ServiceResponse;
import com.finalproject.entity.ServiceEntity;

public class ServiceMapper {

    public static ServiceResponse toResponse(ServiceEntity service) {

        return ServiceResponse.builder()
                .serviceId(service.getId())
                .name(service.getName())
                .description(service.getDescription())
                .durationMinutes(service.getDurationMinutes())
                .isActive(service.getIsActive())
                .build();
        }
}
