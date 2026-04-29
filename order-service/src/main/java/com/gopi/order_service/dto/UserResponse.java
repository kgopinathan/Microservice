package com.gopi.order_service.dto;


import lombok.Data;

@Data
// This mirrors user-service's User entity fields
// when Feign calls user-service, response is mapped to this class
// we only add fields we actually need
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private String phone;
}