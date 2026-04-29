package com.gopi.payment_service.kafka;

import com.gopi.payment_service.entity.Payment;
import com.gopi.payment_service.event.OrderEvent;
import com.gopi.payment_service.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentConsumer {

    private final PaymentRepository paymentRepository;

    @KafkaListener(
            topics = "order-created",
            groupId = "payment-group"
    )
    // @KafkaListener = always watching "order-created" topic
    // When a new message arrives → this method runs automatically
    // groupId = name of this consumer group
    public void consumeOrderEvent(OrderEvent event) {
        log.info("Received order event from Kafka: {}", event);

        // Auto create payment when order event received
        Payment payment = new Payment();
        payment.setOrderId(event.getOrderId());
        payment.setUserId(event.getUserId());
        payment.setAmount(event.getTotalAmount());
        payment.setPaymentMode("AUTO");
        // AUTO = triggered automatically via Kafka
        payment.setStatus("SUCCESS");
        payment.setCreatedAt(LocalDateTime.now().toString());

        paymentRepository.save(payment);

        log.info("Payment auto-created for orderId: {}", event.getOrderId());
    }
}