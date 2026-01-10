package com.ddd.domain.order.aggregate;

import com.ddd.domain.order.entity.OrderItem;
import com.ddd.domain.order.valueobjects.Discount;
import com.ddd.domain.order.valueobjects.OrderId;
import com.ddd.domain.order.valueobjects.OrderStatus;
import com.ddd.domain.product.valueobjects.ProductId;
import com.ddd.domain.shared.valueobjects.Money;
import com.ddd.domain.customer.valueobjects.CustomerId;
import com.ddd.domain.order.valueobjects.Quantity;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor
public final class Order {
    private OrderId orderId;
    private LocalDateTime creationDate;
    private CustomerId customerId;
    private List<OrderItem> items;
    private OrderStatus status;

    public static Order create(CustomerId customerId) {
        return new Order(OrderId.newId(), LocalDateTime.now(), customerId, new ArrayList<>(), OrderStatus.CREATED);
    }

    public static Order rehydrate(OrderId orderId, LocalDateTime creationDate, CustomerId customerId, OrderStatus status) {
        return new Order(orderId, creationDate, customerId, new ArrayList<>(), status);
    }

    public void addItem(ProductId productId, Quantity quantity, Money unitPrice, Discount discount) {
        ensureModifiable();
        items.add(OrderItem.create(orderId, productId, quantity, unitPrice, discount));
        validateOrderItems();
    }

    public void removeItem(OrderId orderId, ProductId productId) {
        ensureModifiable();
        items.removeIf(i -> i.getOrderId().equals(orderId) && i.getProductId().equals(productId));
    }

    public Money total() {
        return null;
    }

    public void markDraft() {
        if(status == OrderStatus.COMPLETED || status == OrderStatus.MANUFACTURING) {
            throw new IllegalStateException("COMPLETED/MANUFACTURING order cannot be marked as DRAFT");
        }
        status = OrderStatus.DRAFT;
    }

    public void startManufacturing() {
        if(status == OrderStatus.COMPLETED) {
            throw new IllegalStateException("Completed order cannot be marked as MANUFACTURING");
        }
        status = OrderStatus.MANUFACTURING;
    }

    private void validateOrderItems() {
        if(items.stream().anyMatch(o -> o.getQuantity().isZero())) {
            throw new IllegalStateException("Order Item quantity must be > 0");
        }
    }

    private void ensureModifiable() {
        if(status == OrderStatus.COMPLETED) {
            throw new IllegalStateException("Completed order cannot be modified");
        }
    }
}
