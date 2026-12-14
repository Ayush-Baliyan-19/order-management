
package com.ayush.ordermanagement.domain.Pricing;

import lombok.Data;
import lombok.AccessLevel;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Data
public class PricingContext {

    private Integer basePrice;
    private Integer productQuantity;

    private List<PricingAddon> addons = new ArrayList<>();

    private String restaurantId;

    private String membershipType;

    private LocalDateTime orderTimestamp;

    public Optional<String> getRestaurantId() {
        return Optional.ofNullable(restaurantId);
    }

    public Optional<String> getMembershipType() {
        return Optional.ofNullable(membershipType);
    }

    public Optional<LocalDateTime> getOrderTimestamp() {
        return Optional.ofNullable(orderTimestamp);
    }
}
