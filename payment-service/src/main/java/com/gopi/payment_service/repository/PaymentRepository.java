package com.gopi.payment_service.repository;

import com.gopi.payment_service.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // get payment by orderId
    // each order should have only one payment
    Optional<Payment> findByOrderId(Long orderId);

    // get all payments by userId
    List<Payment> findByUserId(Long userId);
}