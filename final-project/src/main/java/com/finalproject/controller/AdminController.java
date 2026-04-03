package com.finalproject.controller;

import com.finalproject.dto.ReportSummary;
import com.finalproject.dto.WebResponse;
import com.finalproject.dto.availability.AvailabilitySlotResponse;
import com.finalproject.dto.booking.BookingResponse;
import com.finalproject.entity.ConsultantEntity;
import com.finalproject.entity.PaymentEntity;
import com.finalproject.repository.ConsultantRepository;
import com.finalproject.service.availability.AvailabilitySlotService;
import com.finalproject.service.booking.BookingService;
import com.finalproject.service.payment.PaymentService;
import com.finalproject.service.report.ReportService;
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
    private final ReportService reportService;

    @GetMapping("/consultants")
    public WebResponse<List<ConsultantEntity>> getAllConsultants() {
        List<ConsultantEntity> consultants = consultantRepository.findAll();
        return WebResponse.<List<ConsultantEntity>>builder()
                .status("success")
                .message("Successfully fetched all consultants")
                .data(consultants)
                .build();
    }

    @PatchMapping("/consultants/{id}/activate")
    public WebResponse<ConsultantEntity> activateConsultant(@PathVariable Long id) {
        ConsultantEntity consultant = consultantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consultant not found"));

        consultant.setIsActive(true);
        ConsultantEntity updatedConsultant = consultantRepository.save(consultant);

        return WebResponse.<ConsultantEntity>builder()
                .status("success")
                .message("Consultant activated successfully")
                .data(updatedConsultant)
                .build();
    }

    @PatchMapping("/consultants/{id}/deactivate")
    public WebResponse<ConsultantEntity> deactivateConsultant(@PathVariable Long id) {
        ConsultantEntity consultant = consultantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consultant not found"));

        consultant.setIsActive(false);
        ConsultantEntity updatedConsultant = consultantRepository.save(consultant);

        return WebResponse.<ConsultantEntity>builder()
                .status("success")
                .message("Consultant deactivated successfully")
                .data(updatedConsultant)
                .build();
    }

    @GetMapping("/bookings")
    public WebResponse<List<BookingResponse>> getAllBookings() {
        List<BookingResponse> bookings = bookingService.getAllBookings();
        return WebResponse.<List<BookingResponse>>builder()
                .status("success")
                .message("Successfully fetched all bookings")
                .data(bookings)
                .build();
    }

    @GetMapping("/payments")
    public WebResponse<List<PaymentEntity>> getAllPayments() {
        List<PaymentEntity> payments = paymentService.getAllPayments();
        return WebResponse.<List<PaymentEntity>>builder()
                .status("success")
                .message("Successfully fetched all payments")
                .data(payments)
                .build();
    }

    @GetMapping("/availability")
    public WebResponse<List<AvailabilitySlotResponse>> getAllSlots() {
        List<AvailabilitySlotResponse> slots = slotService.getAllSlots();
        return WebResponse.<List<AvailabilitySlotResponse>>builder()
                .status("success")
                .message("Successfully fetched all slots")
                .data(slots)
                .build();
    }

    @GetMapping("/report")
    public WebResponse<ReportSummary> getSalesSummary() {
        ReportSummary summary = reportService.getSalesSummary();

        return WebResponse.<ReportSummary>builder()
                .status("success")
                .message("Sales summary report generated successfully")
                .data(summary)
                .build();
    }
}

