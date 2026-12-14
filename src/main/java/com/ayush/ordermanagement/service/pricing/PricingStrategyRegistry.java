package com.ayush.ordermanagement.service.pricing;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class PricingStrategyRegistry {

    private final Map<String, PricingStrategy> strategies = new HashMap<>();

    public PricingStrategyRegistry(List<PricingStrategy> pricingStrategies) {
        for (PricingStrategy strategy : pricingStrategies) {
            String key = strategy.getStrategyKey();

            if (strategies.containsKey(key)) {
                throw new IllegalStateException(
                        "Duplicate pricing strategy key: " + key
                );
            }

            strategies.put(key, strategy);
        }
    }

    public PricingStrategy getStrategy(String key) {
        PricingStrategy strategy = strategies.get(key);

        if (strategy == null) {
            throw new IllegalArgumentException(
                    "Unknown pricing strategy: " + key
            );
        }

        return strategy;
    }
}