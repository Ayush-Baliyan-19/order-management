package com.ayush.ordermanagement.controller.internal;

import com.ayush.ordermanagement.dto.Product.request.CreateProductRequest;
import com.ayush.ordermanagement.dto.Product.response.CreateProductResponse;
import com.ayush.ordermanagement.dto.Product.response.ProductResponse;
import com.ayush.ordermanagement.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/internal/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public CreateProductResponse createProduct(
            @RequestBody CreateProductRequest request) {
        return productService.createProduct(request);
    }

    @GetMapping("/{productId}")
    public ProductResponse getProduct(
            @PathVariable Integer productId) {
        return productService.getProduct(productId);
    }
}