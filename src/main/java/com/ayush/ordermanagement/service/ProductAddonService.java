package com.ayush.ordermanagement.service;

import com.ayush.ordermanagement.dto.ProductAddon.request.CreateProductAddonRequest;
import com.ayush.ordermanagement.dto.ProductAddon.response.CreateProductAddonResponse;
import com.ayush.ordermanagement.dto.ProductAddon.response.ProductAddonResponse;

public interface ProductAddonService {

    CreateProductAddonResponse createProductAddon(CreateProductAddonRequest request);

    ProductAddonResponse getProductAddon(Integer addonId);
}