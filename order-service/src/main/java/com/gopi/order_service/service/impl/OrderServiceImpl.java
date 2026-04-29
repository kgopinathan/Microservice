package com.gopi.order_service.service.impl;

import com.gopi.order_service.client.UserClient;
import com.gopi.order_service.dto.OrderRequest;
import com.gopi.order_service.dto.UserResponse;
import com.gopi.order_service.entity.Order;
import com.gopi.order_service.event.OrderEvent;
import com.gopi.order_service.kafka.OrderProducer;
import com.gopi.order_service.repository.OrderRepository;
import com.gopi.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserClient userClient;
    // Feign injects this automatically because of @EnableFeignClients
    private final OrderProducer orderProducer;

    @Override
    public Order createOrder(OrderRequest request) {
        log.info("Creating order for userId: {}", request.getUserId());
        //validate user exists by calling user-service
        UserResponse user = userClient.getUserById(request.getUserId());
        log.info("User found: {}", user.getName());


        Order order = new Order();
        order.setUserId(request.getUserId());
        order.setProductName(request.getProductName());
        order.setQuantity(request.getQuantity());
        order.setTotalPrice(request.getTotalPrice());
        order.setStatus("PENDING");
        // new orders always start as PENDING
        order.setCreatedAt(LocalDateTime.now().toString());


        Order savedOrder = orderRepository.save(order);
        // Publish event to Kafka
        OrderEvent event = new OrderEvent();
        event.setOrderId(savedOrder.getId());
        event.setUserId(savedOrder.getUserId());
        event.setTotalAmount(savedOrder.getTotalPrice());
        event.setProductName(savedOrder.getProductName());
        event.setStatus("PENDING");

        orderProducer.sendOrderEvent(event);
        log.info("Order event published to Kafka for orderId: {}", savedOrder.getId());

        return savedOrder;
    }

    @Override
    public Order getOrderById(Long id) {
        log.info("Fetching order with id: {}", id);

        return orderRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Order not found with id: {}", id);
                    return new RuntimeException("Order not found with id: " + id);
                });
    }

    @Override
    public List<Order> getOrdersByUserId(Long userId) {
        log.info("Fetching all orders for userId: {}", userId);
        return orderRepository.findByUserId(userId);
    }
}