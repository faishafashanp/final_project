package com.finalproject.service.availability;

import com.finalproject.dto.availability.AvailabilitySlotResponse;
import com.finalproject.dto.availability.CreateAvailabilitySlotRequest;
import com.finalproject.entity.AvailabilitySlotEntity;
import com.finalproject.entity.ConsultantEntity;
import com.finalproject.entity.ServiceEntity;
import com.finalproject.mapper.AvailabilitySlotMapper;
import com.finalproject.repository.AvailabilitySlotRepository;
import com.finalproject.repository.ConsultantRepository;
import com.finalproject.repository.ServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AvailabilitySlotServiceImpl implements AvailabilitySlotService{

    private final AvailabilitySlotRepository slotRepository;
    private final ConsultantRepository consultantRepository;
    private final ServiceRepository serviceRepository;

    @Override
    public AvailabilitySlotResponse createSlot(CreateAvailabilitySlotRequest request, Long consultantId) {

        ConsultantEntity consultant = consultantRepository.findById(consultantId)
                .orElseThrow(() -> new RuntimeException("Consultant not found"));

        ServiceEntity service = serviceRepository.findById(request.getServiceId())
                .orElseThrow(() -> new RuntimeException("Service not found"));

        AvailabilitySlotEntity slot = AvailabilitySlotEntity.builder()
                .consultant(consultant)
                .service(service)
                .date(request.getDate())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .isBooked(false)
                .build();

        slotRepository.save(slot);

        return AvailabilitySlotMapper.toResponse(slot);
    }

    @Override
    public List<AvailabilitySlotResponse> getConsultantSlots(Long consultantId) {

        return slotRepository.findByConsultantId(consultantId)
                .stream()
                .map(AvailabilitySlotMapper::toResponse)
                .toList();
    }

    public List<AvailabilitySlotResponse> getAllSlots() {
        return slotRepository.findAll()
                .stream()
                .map(AvailabilitySlotMapper::toResponse)
                .toList();
    }
}
