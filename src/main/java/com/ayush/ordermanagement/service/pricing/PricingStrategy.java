package com.ayush.ordermanagement.service.pricing;

import com.ayush.ordermanagement.domain.Pricing.PricingContext;


public interface PricingStrategy {

    String getStrategyKey();

    int calculatePrice(PricingContext context);
}