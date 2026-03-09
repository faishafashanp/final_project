package com.finalproject.service.consultant;

import com.finalproject.dto.consultant.ConsultantResponse;
import com.finalproject.entity.ConsultantEntity;
import com.finalproject.mapper.ConsultantMapper;
import com.finalproject.repository.ConsultantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConsultantServiceImpl implements ConsultantService{

    private final ConsultantRepository consultantRepository;

    @Override
    public List<ConsultantResponse> getConsultants(Long serviceId, String experienceLevel) {

        return consultantRepository
                .findByExperienceLevel(
                        ConsultantEntity.ExperienceLevel.valueOf(experienceLevel))
                .stream()
                .map(ConsultantMapper::toResponse)
                .toList();
    }
}
