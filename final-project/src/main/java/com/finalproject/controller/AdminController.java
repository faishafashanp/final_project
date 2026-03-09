package com.finalproject.controller;

import com.finalproject.entity.ConsultantEntity;
import com.finalproject.repository.ConsultantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final ConsultantRepository consultantRepository;

    @GetMapping("/consultants")
    public List<ConsultantEntity> getAllConsultants() {
        return consultantRepository.findAll();
    }

    @PatchMapping("/consultants/{id}/activate")
    public ConsultantEntity activateConsultant(@PathVariable Long id) {

        ConsultantEntity consultant = consultantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consultant not found"));

        consultant.setIsActive(true);

        return consultantRepository.save(consultant);
    }

    @PatchMapping("/consultants/{id}/deactivate")
    public ConsultantEntity deactivateConsultant(@PathVariable Long id) {

        ConsultantEntity consultant = consultantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consultant not found"));

        consultant.setIsActive(false);

        return consultantRepository.save(consultant);
    }

}