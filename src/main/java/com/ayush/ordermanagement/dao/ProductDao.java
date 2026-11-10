package com.ayush.ordermanagement.dao;

import com.ayush.ordermanagement.domain.Product.Product;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import java.util.List;
import java.util.Optional;

@RegisterBeanMapper(Product.class)
public interface ProductDao {

    @SqlUpdate("""
        INSERT INTO products (
            name,
            description,
            current_price,
            is_active
        )
        VALUES (
            :name,
            :description,
            :currentPrice,
            :isActive
        )
        """)
    @GetGeneratedKeys("product_id")
    Integer createProduct(@BindBean Product product);

    @SqlQuery("""
        SELECT
            product_id AS productId,
            name,
            description,
            current_price AS currentPrice,
            is_active AS isActive
        FROM products
        WHERE product_id = :productId
        """)
    Optional<Product> getProductById(
            @Bind("productId") Integer productId
    );

    @SqlQuery("""
        SELECT
            product_id AS productId,
            name,
            description,
            current_price AS currentPrice,
            is_active AS isActive
        FROM products
        WHERE is_active = TRUE
        """)
    List<Product> getAllActiveProducts();

    @SqlUpdate("""
        UPDATE products
        SET name = :name,
            description = :description,
            current_price = :currentPrice,
            is_active = :isActive
        WHERE product_id = :productId
        """)
    int updateProduct(@BindBean Product product);

    @SqlUpdate("""
        UPDATE products
        SET is_active = FALSE
        WHERE product_id = :productId
        """)
    int deactivateProduct(
            @Bind("productId") Integer productId
    );
}