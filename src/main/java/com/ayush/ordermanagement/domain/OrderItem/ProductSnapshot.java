package com.ayush.ordermanagement.domain.OrderItem;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductSnapshot {

    private String name;
    private String description;
    private Integer unitPrice;
    private List<AddonSnapshot> addons;
}