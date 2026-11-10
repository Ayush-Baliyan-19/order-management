package com.ayush.ordermanagement.dto.OrderItem.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemResponse {

    private Integer orderItemId;
    private Integer productId;
    private Integer quantity;
    private ProductSnapshotResponse productSnapshot;
    private Integer itemTotal;
}