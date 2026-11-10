package com.ayush.ordermanagement.dto.OrderItem.request;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemRequest {

    private Integer productId;
    private Integer quantity;
    private List<AddonRequest> addons;
}