package com.gopi.order_service.kafka;

import com.gopi.order_service.event.OrderEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderProducer {

    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;
    // KafkaTemplate = Spring tool to SEND messages to Kafka

    private static final String TOPIC = "order-created";
    // Topic = folder/channel in Kafka where messages go

    public void sendOrderEvent(OrderEvent event) {
        log.info("Sending order event to Kafka topic '{}': {}", TOPIC, event);

        kafkaTemplate.send(TOPIC, event);
        // send(topicName, message)
        // Kafka stores this message in "order-created" topic
        // payment-service will pick it up automatically

        log.info("Order event sent successfully for orderId: {}", event.getOrderId());
    }
}