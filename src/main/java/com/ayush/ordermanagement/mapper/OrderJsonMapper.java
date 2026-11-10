package com.ayush.ordermanagement.mapper;

import com.ayush.ordermanagement.domain.Order.ShippingDetails;
import com.ayush.ordermanagement.domain.OrderItem.OrderItem;
import com.ayush.ordermanagement.domain.OrderItem.ProductSnapshot;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

@Component
@RequiredArgsConstructor
public class OrderJsonMapper {

    private final JsonMapper jsonMapper;

    public String toItemsJson(List<OrderItem> items) {
        try {
            return jsonMapper.writeValueAsString(items);
        } catch (JacksonException e) {
            throw new IllegalArgumentException("Failed to serialize order items", e);
        }
    }

    public List<OrderItem> toItems(String json) {
        try {
            return jsonMapper.readValue(
                    json,
                    new TypeReference<List<OrderItem>>() {}
            );
        } catch (JacksonException e) {
            throw new IllegalArgumentException("Failed to deserialize order items", e);
        }
    }

    public String toShippingDetailsJson(ShippingDetails details) {
        try {
            return jsonMapper.writeValueAsString(details);
        } catch (JacksonException e) {
            throw new IllegalArgumentException("Failed to serialize shipping details", e);
        }
    }

    public ShippingDetails toShippingDetails(String json) {
        try {
            return jsonMapper.readValue(json, ShippingDetails.class);
        } catch (JacksonException e) {
            throw new IllegalArgumentException("Failed to deserialize shipping details", e);
        }
    }

    public String toProductSnapshotJson(ProductSnapshot snapshot) {
        return jsonMapper.writeValueAsString(snapshot);
    }

    public ProductSnapshot toProductSnapshot(String json) {
        return jsonMapper.readValue(json, ProductSnapshot.class);
    }
}