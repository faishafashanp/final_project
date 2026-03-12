package com.finalproject.service.payment;

import com.finalproject.dto.payment.CreatePaymentRequest;
import com.finalproject.dto.payment.PaymentResponse;
import com.finalproject.entity.PaymentEntity;

import java.util.List;

public interface PaymentService {

    PaymentResponse createPayment(CreatePaymentRequest request);

    List<PaymentEntity> getAllPayments();
}
