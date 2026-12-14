package com.ayush.ordermanagement.service.pricing.impl;

import com.ayush.ordermanagement.domain.Pricing.PricingContext;
import com.ayush.ordermanagement.service.pricing.PricingStrategy;
import org.springframework.stereotype.Service;

@Service
public class DefaultPricingStrategy implements PricingStrategy {

    @Override
    public String getStrategyKey() {
        return "DEFAULT";
    }

    @Override
    public int calculatePrice(PricingContext context) {
        int addonTotal = context.getAddons()
                .stream()
                .mapToInt(addon -> addon.getUnitPrice() * addon.getQuantity())
                .sum();
        return (context.getBasePrice() + addonTotal) * context.getProductQuantity();
    }
}
