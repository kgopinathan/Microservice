package com.gopi.payment_service.service;


import com.gopi.payment_service.dto.PaymentRequest;
import com.gopi.payment_service.entity.Payment;
import java.util.List;

public interface PaymentService {

    Payment processPayment(PaymentRequest request);

    Payment getPaymentByOrderId(Long orderId);

    List<Payment> getPaymentsByUserId(Long userId);
}