package com.ayush.ordermanagement.domain.Product;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    private Integer productId;
    private String name;
    private String description;
    private Integer currentPrice;
    private Boolean isActive;
}