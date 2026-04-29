package com.gopi.payment_service.dto;

import lombok.Data;

@Data
public class PaymentRequest {
    private Long orderId;
    private Long userId;
    private Double amount;
    private String paymentMode;  // UPI, CREDIT_CARD, DEBIT_CARD
}