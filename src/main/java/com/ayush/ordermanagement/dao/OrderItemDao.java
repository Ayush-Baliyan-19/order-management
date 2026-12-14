
package com.ayush.ordermanagement.dao;

import com.ayush.ordermanagement.domain.OrderItem.OrderItem;
import com.ayush.ordermanagement.domain.OrderItem.ProductSnapshot;
import org.jdbi.v3.core.Handle;
import org.jdbi.v3.json.Json;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import java.util.List;

@RegisterBeanMapper(OrderItem.class)
public interface OrderItemDao {

    @SqlUpdate("""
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
                :productSnapshot,
                :itemTotal
            )
            """)
    void createOrderItem(
            @Bind("orderId") String orderId,
            @Bind("productId") Integer productId,
            @Bind("quantity") Integer quantity,
            @Bind("productSnapshot") @Json ProductSnapshot productSnapshot,
            @Bind("itemTotal") Integer itemTotal
    );

    default void createOrderItems(Handle handle, List<OrderItem> orderItems) {
        if (orderItems == null || orderItems.isEmpty()) {
            return;
        }

        OrderItemDao dao = handle.attach(OrderItemDao.class);

        for (OrderItem item : orderItems) {
            dao.createOrderItem(
                    item.getOrderId(),
                    item.getProductId(),
                    item.getQuantity(),
                    item.getProductSnapshot(),
                    item.getItemTotal()
            );
        }
    }

    @SqlQuery("""
            SELECT
                order_item_id AS orderItemId,
                order_id AS orderId,
                product_id AS productId,
                quantity,
                product_snapshot AS productSnapshot,
                item_total AS itemTotal
            FROM order_items
            WHERE order_id = :orderId
            ORDER BY order_item_id
            """)
    List<OrderItem> getOrderItems(
            @Bind("orderId") String orderId
    );

    static OrderItemDao attach(Handle handle) {
        return handle.attach(OrderItemDao.class);
    }
}
