package com.finalproject.mapper;

import com.finalproject.dto.payment.PaymentResponse;
import com.finalproject.entity.PaymentEntity;

public class PaymentMapper {

    public static PaymentResponse toResponse(PaymentEntity payment) {

        return PaymentResponse.builder()
                .paymentId(payment.getId())
                .bookingId(payment.getBooking().getId())
                .amount(payment.getAmount())
                .paymentStatus(payment.getPaymentStatus().name())
                .paymentMethod(payment.getPaymentMethod())
                .paidAt(payment.getPaidAt())
                .build();
    }
}
