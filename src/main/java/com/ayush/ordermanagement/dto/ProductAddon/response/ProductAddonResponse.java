package com.ayush.ordermanagement.dto.ProductAddon.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductAddonResponse {

    private Integer productId;
    private Integer addonId;
    private String name;
    private String description;
    private Integer currentPrice;
    private Boolean isActive;
}