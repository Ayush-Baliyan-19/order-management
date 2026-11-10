package com.ayush.ordermanagement.domain.ProductAddon;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductAddon {

    private Integer productId;
    private Integer addonId;
    private String name;
    private String description;
    private Integer currentPrice;
    private Boolean isActive;
}