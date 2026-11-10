package com.ayush.ordermanagement.dao;

import com.ayush.ordermanagement.domain.ProductAddon.ProductAddon;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import java.util.List;
import java.util.Optional;

@RegisterBeanMapper(ProductAddon.class)
public interface ProductAddonDao {

    @SqlUpdate("""
        INSERT INTO product_addons (
            product_id,
            name,
            description,
            current_price,
            is_active
        )
        VALUES (
            :productId,
            :name,
            :description,
            :currentPrice,
            :isActive
        )
        """)
    @GetGeneratedKeys("addon_id")
    Integer createProductAddon(@BindBean ProductAddon addon);

    @SqlQuery("""
        SELECT
            product_id AS productId,
            addon_id AS addonId,
            name,
            description,
            current_price AS currentPrice,
            is_active AS isActive
        FROM product_addons
        WHERE addon_id = :addonId
        """)
    Optional<ProductAddon> getProductAddon(
            @Bind("addonId") Integer addonId
    );

    @SqlQuery("""
        SELECT
            product_id AS productId,
            addon_id AS addonId,
            name,
            description,
            current_price AS currentPrice,
            is_active AS isActive
        FROM product_addons
        WHERE product_id = :productId
        ORDER BY addon_id
        """)
    List<ProductAddon> getAddonsByProductId(
            @Bind("productId") Integer productId
    );

    @SqlQuery("""
        SELECT
            product_id AS productId,
            addon_id AS addonId,
            name,
            description,
            current_price AS currentPrice,
            is_active AS isActive
        FROM product_addons
        WHERE product_id = :productId
          AND is_active = TRUE
        ORDER BY addon_id
        """)
    List<ProductAddon> getActiveAddonsByProductId(
            @Bind("productId") Integer productId
    );

    @SqlUpdate("""
        UPDATE product_addons
        SET name = :name,
            description = :description,
            current_price = :currentPrice,
            is_active = :isActive
        WHERE addon_id = :addonId
        """)
    int updateProductAddon(@BindBean ProductAddon addon);

    @SqlUpdate("""
        UPDATE product_addons
        SET is_active = FALSE
        WHERE addon_id = :addonId
        """)
    int deactivateProductAddon(
            @Bind("addonId") Integer addonId
    );
}