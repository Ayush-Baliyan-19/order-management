package com.ayush.ordermanagement.dto.ProductAddon.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateProductAddonResponse {

    private Integer addonId;
    private Integer productId;
}