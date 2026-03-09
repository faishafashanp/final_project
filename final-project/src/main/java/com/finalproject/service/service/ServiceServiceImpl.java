package com.finalproject.service.service;

import com.finalproject.dto.service.ServiceResponse;
import com.finalproject.mapper.ServiceMapper;
import com.finalproject.repository.ServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceServiceImpl implements ServiceService{

    private final ServiceRepository serviceRepository;

    @Override
    public List<ServiceResponse> getAllServices() {

        return serviceRepository.findAll()
                .stream()
                .map(ServiceMapper::toResponse)
                .toList();
    }
}
