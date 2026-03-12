package com.finalproject.controller;

import com.finalproject.dto.availability.AvailabilitySlotResponse;
import com.finalproject.dto.booking.BookingResponse;
import com.finalproject.entity.AvailabilitySlotEntity;
import com.finalproject.entity.ConsultantEntity;
import com.finalproject.entity.PaymentEntity;
import com.finalproject.repository.ConsultantRepository;
import com.finalproject.service.availability.AvailabilitySlotService;
import com.finalproject.service.booking.BookingService;
import com.finalproject.service.payment.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final ConsultantRepository consultantRepository;
    private final BookingService bookingService;
    private final PaymentService paymentService;
    private final AvailabilitySlotService slotService;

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

    @GetMapping("/bookings")
    public List<BookingResponse> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @GetMapping("/payments")
    public List<PaymentEntity> getAllPayments() {
        return paymentService.getAllPayments();
    }

    @GetMapping("/slots")
    public List<AvailabilitySlotResponse> getAllSlots() {
        return slotService.getAllSlots();
    }
}

