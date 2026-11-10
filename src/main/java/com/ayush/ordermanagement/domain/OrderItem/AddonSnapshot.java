package com.ayush.ordermanagement.domain.OrderItem;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddonSnapshot {

    private Integer addonId;
    private String name;
    private Integer unitPrice;
    private Integer quantity;
}