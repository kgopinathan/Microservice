package com.gopi.payment_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long orderId;
    // which order this payment is for

    @Column(nullable = false)
    private Long userId;
    // who is paying

    @Column(nullable = false)
    private Double amount;

    @Column(nullable = false)
    private String paymentMode;
    // CREDIT_CARD, DEBIT_CARD, UPI, NET_BANKING

    @Column(nullable = false)
    private String status;
    // PENDING, SUCCESS, FAILED

    private String createdAt;
}