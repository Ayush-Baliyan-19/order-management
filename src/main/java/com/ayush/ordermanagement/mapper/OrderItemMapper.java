package com.ayush.ordermanagement.mapper;

import com.ayush.ordermanagement.domain.OrderItem.AddonSnapshot;
import com.ayush.ordermanagement.domain.OrderItem.OrderItem;
import com.ayush.ordermanagement.domain.OrderItem.ProductSnapshot;
import com.ayush.ordermanagement.dto.OrderItem.response.AddonSnapshotResponse;
import com.ayush.ordermanagement.dto.OrderItem.response.OrderItemResponse;
import com.ayush.ordermanagement.dto.OrderItem.response.ProductSnapshotResponse;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderItemMapper {

    public OrderItemResponse toResponse(OrderItem orderItem) {

        return OrderItemResponse.builder()
                .orderItemId(orderItem.getOrderItemId())
                .productId(orderItem.getProductId())
                .quantity(orderItem.getQuantity())
                .productSnapshot(toSnapshotResponse(orderItem.getProductSnapshot()))
                .itemTotal(orderItem.getItemTotal())
                .build();
    }

    public ProductSnapshotResponse toSnapshotResponse(ProductSnapshot snapshot) {

        return ProductSnapshotResponse.builder()
                .name(snapshot.getName())
                .description(snapshot.getDescription())
                .unitPrice(snapshot.getUnitPrice())
                .addons(snapshot.getAddons().stream()
                        .map(this::toAddonSnapshotResponse)
                        .toList())
                .build();
    }

    public AddonSnapshotResponse toAddonSnapshotResponse(AddonSnapshot addon) {

        return AddonSnapshotResponse.builder()
                .addonId(addon.getAddonId())
                .name(addon.getName())
                .unitPrice(addon.getUnitPrice())
                .quantity(addon.getQuantity())
                .build();
    }

    public List<OrderItemResponse> toResponseList(List<OrderItem> items) {
        return items.stream()
                .map(this::toResponse)
                .toList();
    }
}