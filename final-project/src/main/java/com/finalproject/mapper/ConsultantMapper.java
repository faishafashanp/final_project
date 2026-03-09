package com.finalproject.mapper;

import com.finalproject.dto.consultant.ConsultantResponse;
import com.finalproject.entity.ConsultantEntity;

public class ConsultantMapper {

    public static ConsultantResponse toResponse(ConsultantEntity consultant) {

        return ConsultantResponse.builder()
                .consultantId(consultant.getId())
                .name(consultant.getUser().getName())
                .experienceLevel(consultant.getExperienceLevel().name())
                .hourlyRate(consultant.getHourlyRate())
                .isActive(consultant.getIsActive())
                .build();
    }
}
