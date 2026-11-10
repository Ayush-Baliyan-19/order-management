package com.ayush.ordermanagement.dao;

import com.ayush.ordermanagement.domain.OrderItem.OrderItem;
import com.ayush.ordermanagement.domain.OrderItem.ProductSnapshot;
import com.ayush.ordermanagement.mapper.OrderJsonMapper;

import lombok.RequiredArgsConstructor;
import org.jdbi.v3.core.Handle;
import org.jdbi.v3.core.Jdbi;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class OrderItemDao {

    private final Jdbi jdbi;
    private final OrderJsonMapper orderJsonMapper;

    public void createOrderItems(Handle handle, List<OrderItem> orderItems) {

        if (orderItems == null || orderItems.isEmpty()) {
            return;
        }

        var batch = handle.prepareBatch("""
        INSERT INTO order_items (
            order_id,
            product_id,
            quantity,
            product_snapshot,
            item_total
        )
        VALUES (
            :orderId,
            :productId,
            :quantity,
            CAST(:productSnapshot AS JSON),
            :itemTotal
        )
        """);

        for (OrderItem item : orderItems) {
            batch.bind("orderId", item.getOrderId())
                    .bind("productId", item.getProductId())
                    .bind("quantity", item.getQuantity())
                    .bind("productSnapshot",
                            orderJsonMapper.toProductSnapshotJson(item.getProductSnapshot()))
                    .bind("itemTotal", item.getItemTotal())
                    .add();
        }

        batch.execute();
    }
    public List<OrderItem> getOrderItems(String orderId) {

        return jdbi.withHandle(handle ->
                handle.createQuery("""
                SELECT
                    order_item_id,
                    order_id,
                    product_id,
                    quantity,
                    product_snapshot,
                    item_total
                FROM order_items
                WHERE order_id = :orderId
                ORDER BY order_item_id
                """)
                        .bind("orderId", orderId)
                        .map((rs, ctx) -> OrderItem.builder()
                                .orderItemId(rs.getInt("order_item_id"))
                                .orderId(rs.getString("order_id"))
                                .productId(rs.getInt("product_id"))
                                .quantity(rs.getInt("quantity"))
                                .productSnapshot(
                                        orderJsonMapper.toProductSnapshot(
                                                rs.getString("product_snapshot")
                                        )
                                )
                                .itemTotal(rs.getInt("item_total"))
                                .build()
                        )
                        .list()
        );
    }
}