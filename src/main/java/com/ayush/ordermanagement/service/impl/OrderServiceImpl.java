
package com.ayush.ordermanagement.service.impl;

import com.ayush.ordermanagement.dao.OrderDao;
import com.ayush.ordermanagement.dao.OrderItemDao;

import com.ayush.ordermanagement.domain.Order.Order;
import com.ayush.ordermanagement.domain.Order.OrderStatus;
import com.ayush.ordermanagement.domain.OrderItem.OrderItem;

import com.ayush.ordermanagement.dto.Order.request.CreateOrderRequest;
import com.ayush.ordermanagement.dto.Order.response.CreateOrderResponse;
import com.ayush.ordermanagement.dto.Order.response.OrderResponse;

import com.ayush.ordermanagement.mapper.OrderMapper;
import com.ayush.ordermanagement.service.OrderItemService;
import com.ayush.ordermanagement.service.OrderService;

import lombok.RequiredArgsConstructor;

import org.jdbi.v3.core.Jdbi;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final Jdbi jdbi;

    private final OrderDao orderDao;
    private final OrderItemDao orderItemDao;

    private final OrderItemService orderItemService;
    private final OrderMapper orderMapper;

    @Override
    public CreateOrderResponse createOrder(CreateOrderRequest request) {

        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new IllegalArgumentException(
                    "Order must contain at least one item"
            );
        }

        List<OrderItem> orderItems =
                orderItemService.createOrderItems(request.getItems());

        String orderId = UUID.randomUUID().toString();

        int cartTotal = orderItems.stream()
                .mapToInt(OrderItem::getItemTotal)
                .sum();

        orderItems.forEach(item -> item.setOrderId(orderId));

        Order order = Order.builder()
                .orderId(orderId)
                .status(OrderStatus.CREATED)
                .items(orderItems)
                .cartTotal(cartTotal)
                .shippingDetails(
                        orderMapper.toDomain(request.getShippingDetails())
                )
                .createdAt(LocalDateTime.now())
                .build();

        jdbi.useTransaction(handle -> {
            orderDao.createOrder(handle, order);
            orderItemDao.createOrderItems(handle, orderItems);
        });

        return orderMapper.toCreateResponse(order);
    }

    @Override
    public OrderResponse getOrder(String orderId) {

        Order order = orderDao.getOrderById(orderId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Order not found: " + orderId
                        )
                );

        List<OrderItem> items = orderItemDao.getOrderItems(orderId);

        order.setItems(items);

        return orderMapper.toResponse(order);
    }
}
