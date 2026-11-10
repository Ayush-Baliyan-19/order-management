package com.ayush.ordermanagement.dto.OrderItem.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddonSnapshotResponse {

    private Integer addonId;
    private String name;
    private Integer unitPrice;
    private Integer quantity;
}