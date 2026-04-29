package com.gopi.payment_service.client;

import com.gopi.payment_service.dto.OrderResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ORDER-SERVICE")
// must match spring.application.name in order-service yml
public interface OrderClient {

    @GetMapping("/orders/{id}")
        // must match exactly the endpoint in OrderController
    OrderResponse getOrderById(@PathVariable Long id);
}