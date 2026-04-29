package com.gopi.payment_service.service;


import com.gopi.payment_service.client.OrderClient;
import com.gopi.payment_service.dto.OrderResponse;
import com.gopi.payment_service.dto.PaymentRequest;
import com.gopi.payment_service.entity.Payment;
import com.gopi.payment_service.repository.PaymentRepository;
import com.gopi.payment_service.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderClient orderClient;

    @Override
    public Payment processPayment(PaymentRequest request) {
        log.info("Processing payment for orderId: {}", request.getOrderId());

        // validate order exists by calling order-service
        OrderResponse order = orderClient.getOrderById(request.getOrderId());
        log.info("Order found: {}", order.getProductName());

        // check if payment already done for this order
        if (paymentRepository.findByOrderId(request.getOrderId()).isPresent()) {
            log.error("Payment already done for orderId: {}", request.getOrderId());
            throw new RuntimeException("Payment already processed for orderId: "
                    + request.getOrderId());
        }

        //  build payment entity
        Payment payment = new Payment();
        payment.setOrderId(request.getOrderId());
        payment.setUserId(request.getUserId());
        payment.setAmount(request.getAmount());
        payment.setPaymentMode(request.getPaymentMode());
        payment.setStatus("SUCCESS");
        // in real world this would call a payment gateway
        // for now we directly mark as SUCCESS
        payment.setCreatedAt(LocalDateTime.now().toString());

        // save to paymentdb
        Payment savedPayment = paymentRepository.save(payment);
        log.info("Payment processed successfully with id: {}", savedPayment.getId());

        return savedPayment;
    }

    @Override
    public Payment getPaymentByOrderId(Long orderId) {
        log.info("Fetching payment for orderId: {}", orderId);

        return paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> {
                    log.error("Payment not found for orderId: {}", orderId);
                    return new RuntimeException("Payment not found for orderId: " + orderId);
                });
    }

    @Override
    public List<Payment> getPaymentsByUserId(Long userId) {
        log.info("Fetching all payments for userId: {}", userId);
        return paymentRepository.findByUserId(userId);
    }
}