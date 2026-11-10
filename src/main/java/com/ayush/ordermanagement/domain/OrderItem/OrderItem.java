package com.ayush.ordermanagement.domain.OrderItem;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {

    private Integer orderItemId;
    private String orderId;
    private Integer productId;
    private Integer quantity;
    private ProductSnapshot productSnapshot;
    private Integer itemTotal;
}