package com.ayush.ordermanagement.service.impl;

import com.ayush.ordermanagement.dao.ProductAddonDao;
import com.ayush.ordermanagement.dao.ProductDao;
import com.ayush.ordermanagement.domain.ProductAddon.ProductAddon;
import com.ayush.ordermanagement.dto.ProductAddon.request.CreateProductAddonRequest;
import com.ayush.ordermanagement.dto.ProductAddon.response.CreateProductAddonResponse;
import com.ayush.ordermanagement.dto.ProductAddon.response.ProductAddonResponse;
import com.ayush.ordermanagement.mapper.ProductAddonMapper;
import com.ayush.ordermanagement.service.ProductAddonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductAddonServiceImpl implements ProductAddonService {

    private final ProductAddonDao productAddonDao;
    private final ProductDao productDao;
    private final ProductAddonMapper productAddonMapper;

    @Override
    public CreateProductAddonResponse createProductAddon(CreateProductAddonRequest request) {

        // Ensure the parent product exists and is active.
        productDao.getProductById(request.getProductId())
                .filter(product -> Boolean.TRUE.equals(product.getIsActive()))
                .orElseThrow(() ->
                        new RuntimeException(
                                "Active product not found: " + request.getProductId()
                        )
                );

        ProductAddon addon = productAddonMapper.toDomain(request);

        Integer addonId = productAddonDao.createProductAddon(addon);

        addon.setAddonId(addonId);

        return productAddonMapper.toCreateResponse(addon);
    }

    @Override
    public ProductAddonResponse getProductAddon(Integer addonId) {

        ProductAddon addon = productAddonDao.getProductAddon(addonId)
                .orElseThrow(() ->
                        new RuntimeException("Product addon not found: " + addonId)
                );

        return productAddonMapper.toResponse(addon);
    }
}