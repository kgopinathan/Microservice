package com.gopi.order_service.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
// This is the MESSAGE we send to Kafka
// Think of it like a letter we put in the postbox
// payment-service will read this letter
public class OrderEvent {

    private Long orderId;
    private Long userId;
    private Double totalAmount;
    private String productName;
    private String status;
}