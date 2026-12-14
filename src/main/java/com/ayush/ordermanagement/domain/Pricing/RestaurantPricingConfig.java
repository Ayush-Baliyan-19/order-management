
package com.ayush.ordermanagement.domain.Pricing;

import com.ayush.ordermanagement.domain.Pricing.PricingRules.DefaultPricingRule;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.*;
import org.jdbi.v3.json.Json;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "pricing_type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = DefaultPricingRule.class, name = "DEFAULT"),
})
public class RestaurantPricingConfig {

    private String restaurantId;

    private String pricingType;

    @Json
    private Map<String, Object> pricingRules;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
