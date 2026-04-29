package com.gopi.order_service.client;

import com.gopi.order_service.dto.UserResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "USER-SERVICE")
// name = "user-service" must EXACTLY match
// spring.application.name in user-service's application.yml
public interface UserClient {

    @GetMapping("/users/{id}")
        // this must EXACTLY match the endpoint in UserController of user-service
    UserResponse getUserById(@PathVariable Long id);
}