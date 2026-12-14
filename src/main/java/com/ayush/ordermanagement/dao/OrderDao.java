
package com.ayush.ordermanagement.dao;

import com.ayush.ordermanagement.domain.Order.Order;
import com.ayush.ordermanagement.domain.Order.ShippingDetails;
import org.jdbi.v3.core.Handle;
import org.jdbi.v3.json.Json;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import java.sql.Timestamp;
import java.util.Optional;

@RegisterBeanMapper(Order.class)
public interface OrderDao {

    @SqlUpdate("""
            INSERT INTO orders (
                order_id,
                status,
                shipping_details,
                total_amount,
                created_at
            )
            VALUES (
                :orderId,
                :status,
                :shippingDetails,
                :totalAmount,
                :createdAt
            )
            """)
    void createOrder(
            @Bind("orderId") String orderId,
            @Bind("status") String status,
            @Bind("shippingDetails") @Json ShippingDetails shippingDetails,
            @Bind("totalAmount") Integer totalAmount,
            @Bind("createdAt") Timestamp createdAt
    );

    @SqlQuery("""
            SELECT
                order_id,
                status,
                shipping_details,
                total_amount AS cart_total,
                created_at
            FROM orders
            WHERE order_id = :orderId
            """)
    Optional<Order> getOrderById(
            @Bind("orderId") String orderId
    );

    default void createOrder(Handle handle, Order order) {
        OrderDao dao = handle.attach(OrderDao.class);

        dao.createOrder(
                order.getOrderId(),
                order.getStatus().name(),
                order.getShippingDetails(),
                order.getCartTotal(),
                Timestamp.valueOf(order.getCreatedAt())
        );
    }

    static OrderDao attach(Handle handle) {
        return handle.attach(OrderDao.class);
    }
}
