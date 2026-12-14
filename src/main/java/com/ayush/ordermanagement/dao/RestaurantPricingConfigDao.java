package com.ayush.ordermanagement.dao;

import com.ayush.ordermanagement.domain.Pricing.RestaurantPricingConfig;
import org.jdbi.v3.sqlobject.config.RegisterConstructorMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindMethods;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import java.util.Optional;

@RegisterConstructorMapper(RestaurantPricingConfig.class)
public interface RestaurantPricingConfigDao {

    @SqlUpdate("""
            INSERT INTO restaurant_pricing_config
                (restaurant_id, pricing_type, pricing_rules)
            VALUES (:restaurantId, :pricingType, :pricingRules)
            """)
    void create(@BindMethods RestaurantPricingConfig config);

    @SqlQuery("""
            SELECT restaurant_id, pricing_rules, pricing_type created_at, updated_at
            FROM restaurant_pricing_config
            WHERE restaurant_id = :restaurantId
            """)
    Optional<RestaurantPricingConfig> getByRestaurantId(@Bind("restaurantId") String restaurantId);

    @SqlUpdate("""
            UPDATE restaurant_pricing_config
            SET pricing_type = :pricingType,
                pricing_rules = :pricingRules
            WHERE restaurant_id = :restaurantId
            """)
    int update(@BindMethods RestaurantPricingConfig config);
}