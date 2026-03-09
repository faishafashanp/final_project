package com.finalproject.service.payment;

import com.finalproject.dto.payment.CreatePaymentRequest;
import com.finalproject.dto.payment.PaymentResponse;

public interface PaymentService {

    PaymentResponse createPayment(CreatePaymentRequest request);
}
