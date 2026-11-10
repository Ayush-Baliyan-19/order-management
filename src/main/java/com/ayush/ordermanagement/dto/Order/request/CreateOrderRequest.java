package com.ayush.ordermanagement.dto.Order.request;

import com.ayush.ordermanagement.dto.OrderItem.request.OrderItemRequest;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderRequest {

    private List<OrderItemRequest> items;
    private ShippingDetailsRequest shippingDetails;
}