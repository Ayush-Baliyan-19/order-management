package com.ayush.ordermanagement.mapper;

import com.ayush.ordermanagement.domain.Order.Order;
import com.ayush.ordermanagement.domain.Order.ShippingDetails;
import com.ayush.ordermanagement.dto.Order.request.ShippingDetailsRequest;
import com.ayush.ordermanagement.dto.Order.response.CreateOrderResponse;
import com.ayush.ordermanagement.dto.Order.response.OrderResponse;
import com.ayush.ordermanagement.dto.Order.response.ShippingDetailsResponse;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderMapper {
    private final OrderItemMapper orderItemMapper;

    public ShippingDetails toDomain(ShippingDetailsRequest request) {
        if (request == null) {
            return null;
        }

        return ShippingDetails.builder()
                .recipientName(request.getRecipientName())
                .phone(request.getPhone())
                .addressLine(request.getAddressLine())
                .city(request.getCity())
                .postalCode(request.getPostalCode())
                .build();
    }

    public ShippingDetailsResponse toResponse(ShippingDetails shippingDetails) {
        if (shippingDetails == null) {
            return null;
        }

        return ShippingDetailsResponse.builder()
                .recipientName(shippingDetails.getRecipientName())
                .phone(shippingDetails.getPhone())
                .addressLine(shippingDetails.getAddressLine())
                .city(shippingDetails.getCity())
                .postalCode(shippingDetails.getPostalCode())
                .build();
    }

    public CreateOrderResponse toCreateResponse(Order order) {
        return CreateOrderResponse.builder()
                .orderId(order.getOrderId())
                .status(order.getStatus().name())
                .build();
    }

    public OrderResponse toResponse(Order order) {

        return OrderResponse.builder()
                .orderId(order.getOrderId())
                .status(order.getStatus().name())
                .items(orderItemMapper.toResponseList(order.getItems()))
                .cartTotal(order.getCartTotal())
                .shippingDetails(toResponse(order.getShippingDetails()))
                .createdAt(order.getCreatedAt())
                .build();
    }
}