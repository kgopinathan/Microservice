package com.gopi.order_service.service;

import com.gopi.order_service.dto.OrderRequest;
import com.gopi.order_service.entity.Order;
import java.util.List;

public interface OrderService {

    Order createOrder(OrderRequest request);

    Order getOrderById(Long id);

    List<Order> getOrdersByUserId(Long userId);
}