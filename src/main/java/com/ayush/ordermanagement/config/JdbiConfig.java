package com.ayush.ordermanagement.config;

import com.ayush.ordermanagement.dao.ProductAddonDao;
import com.ayush.ordermanagement.dao.ProductDao;
import com.ayush.ordermanagement.dao.RestaurantPricingConfigDao;
import com.fasterxml.jackson.databind.DeserializationFeature;
import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.jackson2.Jackson2Config;
import org.jdbi.v3.jackson2.Jackson2Plugin;
import org.jdbi.v3.sqlobject.SqlObjectPlugin;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.sql.DataSource;

@Configuration
public class JdbiConfig {

    @Bean
    public Jdbi jdbi(DataSource dataSource, ObjectMapper objectMapper) {
        Jdbi jdbi = Jdbi.create(dataSource);

        jdbi.installPlugin(new SqlObjectPlugin());
        jdbi.installPlugin(new Jackson2Plugin());

        objectMapper
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        jdbi.getConfig(Jackson2Config.class).setMapper(objectMapper);

        return jdbi;
    }

    @Bean
    public ProductDao productDao(Jdbi jdbi) {
        return jdbi.onDemand(ProductDao.class);
    }

    @Bean
    public ProductAddonDao productAddonDao(Jdbi jdbi) {
        return jdbi.onDemand(ProductAddonDao.class);
    }

    @Bean
    public RestaurantPricingConfigDao restaurantPricingConfigDao(Jdbi jdbi) {
        return jdbi.onDemand(RestaurantPricingConfigDao.class);
    }
}