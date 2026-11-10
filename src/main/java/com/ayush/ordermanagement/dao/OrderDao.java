package com.ayush.ordermanagement.dao;

import com.ayush.ordermanagement.domain.Order.Order;
import com.ayush.ordermanagement.domain.Order.OrderStatus;
import com.ayush.ordermanagement.mapper.OrderJsonMapper;

import lombok.RequiredArgsConstructor;
import org.jdbi.v3.core.Handle;
import org.jdbi.v3.core.Jdbi;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class OrderDao {

    private final Jdbi jdbi;
    private final OrderJsonMapper orderJsonMapper;

    public void createOrder(Handle handle, Order order) {
        handle.createUpdate("""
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
            CAST(:shippingDetails AS JSON),
            :totalAmount,
            :createdAt
        )
        """)
                .bind("orderId", order.getOrderId())
                .bind("status", order.getStatus().name())
                .bind("shippingDetails",
                        orderJsonMapper.toShippingDetailsJson(order.getShippingDetails()))
                .bind("totalAmount", order.getCartTotal())
                .bind("createdAt", Timestamp.valueOf(order.getCreatedAt()))
                .execute();
    }

    public Optional<Order> getOrderById(String orderId) {

        return jdbi.withHandle(handle ->
                handle.createQuery("""
                SELECT
                    order_id,
                    status,
                    shipping_details,
                    total_amount,
                    created_at
                FROM orders
                WHERE order_id = :orderId
                """)
                        .bind("orderId", orderId)
                        .map((rs, ctx) -> Order.builder()
                                .orderId(rs.getString("order_id"))
                                .status(OrderStatus.valueOf(rs.getString("status")))
                                .shippingDetails(
                                        orderJsonMapper.toShippingDetails(
                                                rs.getString("shipping_details")
                                        )
                                )
                                .cartTotal(rs.getInt("total_amount"))
                                .createdAt(
                                        rs.getTimestamp("created_at").toLocalDateTime()
                                )
                                .build()
                        )
                        .findOne()
        );
    }
}