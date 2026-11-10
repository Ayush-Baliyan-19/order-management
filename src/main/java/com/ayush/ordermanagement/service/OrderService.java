package com.ayush.ordermanagement.service;

import com.ayush.ordermanagement.dto.Order.request.CreateOrderRequest;
import com.ayush.ordermanagement.dto.Order.response.CreateOrderResponse;
import com.ayush.ordermanagement.dto.Order.response.OrderResponse;

public interface OrderService {

    CreateOrderResponse createOrder(CreateOrderRequest request);

    OrderResponse getOrder(String orderId);
}