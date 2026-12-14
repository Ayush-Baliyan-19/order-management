package com.ayush.ordermanagement.domain.Order;

import com.ayush.ordermanagement.domain.OrderItem.OrderItem;
import lombok.*;
import org.jdbi.v3.json.Json;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    private String orderId;

    private OrderStatus status;

    private List<OrderItem> items;

    private Integer cartTotal;

    @Json
    private ShippingDetails shippingDetails;

    private LocalDateTime createdAt;
}