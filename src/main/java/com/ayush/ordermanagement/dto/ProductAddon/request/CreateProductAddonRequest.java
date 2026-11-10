package com.ayush.ordermanagement.dto.ProductAddon.request;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateProductAddonRequest {

    private Integer productId;
    private String name;
    private String description;
    private Integer currentPrice;
}