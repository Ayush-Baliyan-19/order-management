package com.ayush.ordermanagement.dto.Order.response;

import com.ayush.ordermanagement.dto.OrderItem.response.OrderItemResponse;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {

    private String orderId;
    private String status;
    private List<OrderItemResponse> items;
    private Integer cartTotal;
    private ShippingDetailsResponse shippingDetails;
    private LocalDateTime createdAt;
}