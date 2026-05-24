package org.example.ex_03.service;

import java.util.concurrent.atomic.AtomicLong;

import org.example.ex_03.annotation.RequireManagerApproval;
import org.example.ex_03.annotation.RequireOtp;
import org.example.ex_03.dto.PaymentRequest;
import org.example.ex_03.dto.RefundRequest;
import org.example.ex_03.model.Transaction;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final AtomicLong idGenerator = new AtomicLong(1L);

    public Transaction processDomesticPayment(PaymentRequest request) {
        return createTransaction(
                "DOMESTIC",
                generateTransactionCode("DOM"),
                request.getAmount(),
                request.getCurrency()
        );
    }

    @RequireOtp
    public Transaction processInternationalPayment(PaymentRequest request) {
        return createTransaction(
                "INTERNATIONAL",
                generateTransactionCode("INT"),
                request.getAmount(),
                request.getCurrency()
        );
    }

    @RequireManagerApproval
    public Transaction processRefund(RefundRequest request) {
        return createTransaction(
                "REFUND",
                request.getTransactionCode(),
                request.getAmount(),
                "N/A"
        );
    }

    private Transaction createTransaction(String type, String transactionCode, Double amount, String currency) {
        return new Transaction(idGenerator.getAndIncrement(), transactionCode, amount, currency, type);
    }

    private String generateTransactionCode(String prefix) {
        return "TXN-" + prefix + "-" + System.currentTimeMillis();
    }
}

