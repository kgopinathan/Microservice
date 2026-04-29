package com.gopi.order_service.dto;

import lombok.Data;

@Data
public class OrderRequest {
    private Long userId;         // which user is placing order
    private String productName;
    private Integer quantity;
    private Double totalPrice;
}