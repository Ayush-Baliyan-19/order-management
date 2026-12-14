package com.ayush.ordermanagement.service;

import com.ayush.ordermanagement.domain.Pricing.RestaurantPricingConfig;

public interface RestaurantPricingConfigService {

    void create(RestaurantPricingConfig config);

    RestaurantPricingConfig getByRestaurantId(String restaurantId);

    void update(RestaurantPricingConfig config);
}