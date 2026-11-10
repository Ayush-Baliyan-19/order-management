package com.ayush.ordermanagement.service.impl;

import com.ayush.ordermanagement.dao.ProductDao;
import com.ayush.ordermanagement.domain.Product.Product;
import com.ayush.ordermanagement.dto.Product.request.CreateProductRequest;
import com.ayush.ordermanagement.dto.Product.response.CreateProductResponse;
import com.ayush.ordermanagement.dto.Product.response.ProductResponse;
import com.ayush.ordermanagement.mapper.ProductMapper;
import com.ayush.ordermanagement.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductDao productDao;
    private final ProductMapper productMapper;

    @Override
    public CreateProductResponse createProduct(CreateProductRequest request) {

        Product product = productMapper.toDomain(request);

        Integer productId = productDao.createProduct(product);

        product.setProductId(productId);

        return productMapper.toCreateResponse(product);
    }

    @Override
    public ProductResponse getProduct(Integer productId) {

        Product product = productDao.getProductById(productId)
                .orElseThrow(() ->
                        new RuntimeException("Product not found: " + productId)
                );

        return productMapper.toResponse(product);
    }
}