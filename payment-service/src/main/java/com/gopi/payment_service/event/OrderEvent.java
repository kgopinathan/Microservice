package com.gopi.payment_service.event;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
// Mirror of order-service OrderEvent
// payment-service uses this to READ the message from Kafka
public class OrderEvent {

    private Long orderId;
    private Long userId;
    private Double totalAmount;
    private String productName;
    private String status;
}