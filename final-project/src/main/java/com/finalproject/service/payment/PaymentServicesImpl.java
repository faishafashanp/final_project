package com.finalproject.service.payment;

import com.finalproject.dto.payment.CreatePaymentRequest;
import com.finalproject.dto.payment.PaymentResponse;
import com.finalproject.entity.BookingEntity;
import com.finalproject.entity.PaymentEntity;
import com.finalproject.mapper.PaymentMapper;
import com.finalproject.repository.BookingRepository;
import com.finalproject.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentServicesImpl implements PaymentService{

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;

    @Override
    public PaymentResponse createPayment(CreatePaymentRequest request) {

        BookingEntity booking = bookingRepository.findById(request.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        PaymentEntity payment = PaymentEntity.builder()
                .booking(booking)
                .amount(booking.getConsultant().getHourlyRate())
                .paymentMethod(request.getPaymentMethod())
                .paymentStatus(PaymentEntity.PaymentStatus.PAID)
                .paidAt(LocalDateTime.now())
                .build();

        paymentRepository.save(payment);

        return PaymentMapper.toResponse(payment);
    }

    @Override
    public List<PaymentEntity> getAllPayments() {
        return paymentRepository.findAll();
    }
}
