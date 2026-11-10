package com.ayush.ordermanagement.dto.OrderItem.request;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddonRequest {

    private Integer addonId;
    private Integer quantity;
}