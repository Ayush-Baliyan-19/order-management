package com.ayush.ordermanagement.service;

import com.ayush.ordermanagement.dto.Product.request.CreateProductRequest;
import com.ayush.ordermanagement.dto.Product.response.CreateProductResponse;
import com.ayush.ordermanagement.dto.Product.response.ProductResponse;

public interface ProductService {

    CreateProductResponse createProduct(CreateProductRequest request);

    ProductResponse getProduct(Integer productId);
}