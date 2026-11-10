package com.ayush.ordermanagement.service;

import com.ayush.ordermanagement.domain.OrderItem.OrderItem;
import com.ayush.ordermanagement.dto.OrderItem.request.OrderItemRequest;

import java.util.List;

public interface OrderItemService {

    List<OrderItem> createOrderItems(List<OrderItemRequest> requests);
}