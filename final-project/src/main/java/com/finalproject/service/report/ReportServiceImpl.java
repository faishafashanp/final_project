package com.finalproject.service.report;

import com.finalproject.dto.ReportSummary;
import com.finalproject.entity.PaymentEntity;
import com.finalproject.repository.BookingRepository;
import com.finalproject.repository.ConsultantRepository;
import com.finalproject.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService{
    private final BookingRepository bookingRepository;
    private final PaymentRepository paymentRepository;
    private final ConsultantRepository consultantRepository;

    @Override
    public ReportSummary getSalesSummary() {
        Long totalBookings = bookingRepository.count();

        Long activeConsultants = consultantRepository.countByIsActive(true);

        Long completedPayments = paymentRepository.countByPaymentStatus(PaymentEntity.PaymentStatus.PAID);

        BigDecimal totalRevenue = paymentRepository.sumAmountByPaymentStatus(PaymentEntity.PaymentStatus.PAID);

        if (totalRevenue == null) {
            totalRevenue = BigDecimal.ZERO;
        }

        return ReportSummary.builder()
                .totalBookings(totalBookings)
                .activeConsultants(activeConsultants)
                .completedPayments(completedPayments)
                .totalRevenue(totalRevenue)
                .build();
    }
}
