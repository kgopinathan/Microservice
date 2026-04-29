package com.gopi.payment_service.dto;

import lombok.Data;

@Data
// mirrors order-service Order entity
// only fields we need
public class OrderResponse {
    private Long id;
    private Long userId;
    private String productName;
    private Double totalPrice;
    private String status;
}