package com.ayush.ordermanagement.service.impl;

import com.ayush.ordermanagement.domain.OrderItem.AddonSnapshot;
import com.ayush.ordermanagement.domain.OrderItem.OrderItem;
import com.ayush.ordermanagement.domain.OrderItem.ProductSnapshot;

import com.ayush.ordermanagement.dto.OrderItem.request.AddonRequest;
import com.ayush.ordermanagement.dto.OrderItem.request.OrderItemRequest;

import com.ayush.ordermanagement.dto.Product.response.ProductResponse;
import com.ayush.ordermanagement.dto.ProductAddon.response.ProductAddonResponse;

import com.ayush.ordermanagement.service.OrderItemService;
import com.ayush.ordermanagement.service.ProductService;
import com.ayush.ordermanagement.service.ProductAddonService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderItemServiceImpl implements OrderItemService {

    private final ProductService productService;
    private final ProductAddonService productAddonService;

    @Override
    public List<OrderItem> createOrderItems(List<OrderItemRequest> requests) {

        List<OrderItem> orderItems = new ArrayList<>();

        for (OrderItemRequest request : requests) {
            orderItems.add(createOrderItem(request));
        }

        return orderItems;
    }

    private OrderItem createOrderItem(OrderItemRequest request) {

        if (request.getQuantity() == null || request.getQuantity() <= 0) {
            throw new IllegalArgumentException("Invalid product quantity");
        }

        ProductResponse product = productService.getProduct(request.getProductId());

        if (!Boolean.TRUE.equals(product.getIsActive())) {
            throw new IllegalArgumentException("Product is not active");
        }

        List<AddonSnapshot> addonSnapshots = new ArrayList<>();
        int addonTotal = 0;

        if (request.getAddons() != null) {
            for (AddonRequest addonRequest : request.getAddons()) {

                if (addonRequest.getQuantity() == null
                        || addonRequest.getQuantity() <= 0) {
                    throw new IllegalArgumentException("Invalid addon quantity");
                }

                ProductAddonResponse addon =
                        productAddonService.getProductAddon(addonRequest.getAddonId());

                if (!addon.getProductId().equals(request.getProductId())) {
                    throw new IllegalArgumentException(
                            "Addon does not belong to the selected product"
                    );
                }

                if (!Boolean.TRUE.equals(addon.getIsActive())) {
                    throw new IllegalArgumentException("Addon is not active");
                }

                addonSnapshots.add(
                        AddonSnapshot.builder()
                                .addonId(addon.getAddonId())
                                .name(addon.getName())
                                .unitPrice(addon.getCurrentPrice())
                                .quantity(addonRequest.getQuantity())
                                .build()
                );

                addonTotal += addon.getCurrentPrice() * addonRequest.getQuantity();
            }
        }

        ProductSnapshot productSnapshot = ProductSnapshot.builder()
                .name(product.getName())
                .description(product.getDescription())
                .unitPrice(product.getCurrentPrice())
                .addons(addonSnapshots)
                .build();

        int itemTotal = (product.getCurrentPrice() + addonTotal)
                * request.getQuantity();

        return OrderItem.builder()
                .productId(product.getProductId())
                .quantity(request.getQuantity())
                .productSnapshot(productSnapshot)
                .itemTotal(itemTotal)
                .build();
    }
}