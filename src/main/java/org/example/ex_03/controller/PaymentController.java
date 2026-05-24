package org.example.ex_03.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ex_03.dto.PaymentRequest;
import org.example.ex_03.dto.RefundRequest;
import org.example.ex_03.model.Transaction;
import org.example.ex_03.service.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;


    @PostMapping("/domestic")
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction processDomesticPayment(@Valid @RequestBody PaymentRequest request) {
        return paymentService.processDomesticPayment(request);
    }

    @PostMapping("/international")
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction processInternationalPayment(@Valid @RequestBody PaymentRequest request) {
        return paymentService.processInternationalPayment(request);
    }

    @PostMapping("/refund")
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction processRefund(@Valid @RequestBody RefundRequest request) {
        return paymentService.processRefund(request);
    }
}

