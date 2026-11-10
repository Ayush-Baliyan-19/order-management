package com.ayush.ordermanagement.config;

import com.ayush.ordermanagement.dao.ProductAddonDao;
import com.ayush.ordermanagement.dao.ProductDao;
import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.sqlobject.SqlObjectPlugin;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class JdbiConfig {

    @Bean
    public Jdbi jdbi(DataSource dataSource) {
        Jdbi jdbi = Jdbi.create(dataSource);

        jdbi.installPlugin(new SqlObjectPlugin());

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
}