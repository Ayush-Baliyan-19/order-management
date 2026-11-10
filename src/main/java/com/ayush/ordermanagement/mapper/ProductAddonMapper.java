package com.ayush.ordermanagement.mapper;

import com.ayush.ordermanagement.domain.ProductAddon.ProductAddon;
import com.ayush.ordermanagement.dto.ProductAddon.request.CreateProductAddonRequest;
import com.ayush.ordermanagement.dto.ProductAddon.response.CreateProductAddonResponse;
import com.ayush.ordermanagement.dto.ProductAddon.response.ProductAddonResponse;
import org.springframework.stereotype.Component;

@Component
public class ProductAddonMapper {

    public ProductAddon toDomain(CreateProductAddonRequest request) {
        return ProductAddon.builder()
                .productId(request.getProductId())
                .name(request.getName())
                .description(request.getDescription())
                .currentPrice(request.getCurrentPrice())
                .isActive(true)
                .build();
    }

    public CreateProductAddonResponse toCreateResponse(ProductAddon addon) {
        return CreateProductAddonResponse.builder()
                .addonId(addon.getAddonId())
                .productId(addon.getProductId())
                .build();
    }

    public ProductAddonResponse toResponse(ProductAddon addon) {
        return ProductAddonResponse.builder()
                .productId(addon.getProductId())
                .addonId(addon.getAddonId())
                .name(addon.getName())
                .description(addon.getDescription())
                .currentPrice(addon.getCurrentPrice())
                .isActive(addon.getIsActive())
                .build();
    }
}