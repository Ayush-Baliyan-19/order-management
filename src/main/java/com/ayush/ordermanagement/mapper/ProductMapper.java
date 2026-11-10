package com.ayush.ordermanagement.mapper;

import com.ayush.ordermanagement.domain.Product.Product;
import com.ayush.ordermanagement.dto.Product.request.CreateProductRequest;
import com.ayush.ordermanagement.dto.Product.response.CreateProductResponse;
import com.ayush.ordermanagement.dto.Product.response.ProductResponse;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toDomain(CreateProductRequest request) {
        return Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .currentPrice(request.getCurrentPrice())
                .isActive(true)
                .build();
    }

    public CreateProductResponse toCreateResponse(Product product) {
        return CreateProductResponse.builder()
                .productId(product.getProductId())
                .build();
    }

    public ProductResponse toResponse(Product product) {
        return ProductResponse.builder()
                .productId(product.getProductId())
                .name(product.getName())
                .description(product.getDescription())
                .currentPrice(product.getCurrentPrice())
                .isActive(product.getIsActive())
                .build();
    }
}