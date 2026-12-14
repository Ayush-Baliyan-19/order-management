package com.ayush.ordermanagement.domain.OrderItem;

import lombok.*;
import org.jdbi.v3.json.Json;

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

    @Json
    private ProductSnapshot productSnapshot;

    private Integer itemTotal;
}