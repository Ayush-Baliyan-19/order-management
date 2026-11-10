package com.ayush.ordermanagement.controller;

import com.ayush.ordermanagement.dto.Order.request.CreateOrderRequest;
import com.ayush.ordermanagement.dto.Order.response.CreateOrderResponse;
import com.ayush.ordermanagement.dto.Order.response.OrderResponse;
import com.ayush.ordermanagement.service.OrderService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public CreateOrderResponse createOrder(
            @RequestBody CreateOrderRequest request) {
        return orderService.createOrder(request);
    }

    @GetMapping("/{orderId}")
    public OrderResponse getOrder(
            @PathVariable String orderId) {
        return orderService.getOrder(orderId);
    }
}