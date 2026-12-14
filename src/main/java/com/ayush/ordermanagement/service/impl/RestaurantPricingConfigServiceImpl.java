package com.ayush.ordermanagement.service.impl;

import com.ayush.ordermanagement.dao.RestaurantPricingConfigDao;
import com.ayush.ordermanagement.domain.Pricing.RestaurantPricingConfig;
import com.ayush.ordermanagement.service.RestaurantPricingConfigService;
import com.ayush.ordermanagement.service.pricing.PricingStrategyRegistry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class RestaurantPricingConfigServiceImpl implements RestaurantPricingConfigService {

    private final RestaurantPricingConfigDao configDao;
    private final PricingStrategyRegistry registry;

    @Override
    public void create(RestaurantPricingConfig config) {
        validate(config);
        configDao.create(config);
    }

    @Override
    public RestaurantPricingConfig getByRestaurantId(String restaurantId) {
        return configDao.getByRestaurantId(restaurantId)
                .orElseThrow(() -> new NoSuchElementException(
                        "No pricing config for restaurant " + restaurantId));
    }

    @Override
    public void update(RestaurantPricingConfig config) {
        validate(config);
        if (configDao.update(config) == 0) {
            throw new NoSuchElementException(
                    "No pricing config for restaurant " + config.getRestaurantId());
        }
    }

    private void validate(RestaurantPricingConfig config) {
        if (config.getRestaurantId() == null || config.getRestaurantId().isBlank()) {
            throw new IllegalArgumentException("restaurantId is required");
        }
        registry.getStrategy(config.getPricingType());
    }
}