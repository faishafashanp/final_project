package com.finalproject.controller;

import com.finalproject.dto.WebResponse;
import com.finalproject.dto.payment.CreatePaymentRequest;
import com.finalproject.dto.payment.PaymentResponse;
import com.finalproject.service.payment.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WebResponse<PaymentResponse> createPayment(@RequestBody CreatePaymentRequest request) {

        PaymentResponse response = paymentService.createPayment(request);

        return WebResponse.<PaymentResponse>builder()
                .status("success")
                .message("Payment initiated successfully")
                .data(response)
                .build();
    }
}
