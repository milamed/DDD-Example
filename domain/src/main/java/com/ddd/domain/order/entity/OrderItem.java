package com.ddd.domain.order.entity;

import com.ddd.domain.order.valueobjects.Discount;
import com.ddd.domain.order.valueobjects.OrderId;
import com.ddd.domain.product.valueobjects.ProductId;
import com.ddd.domain.shared.valueobjects.Money;
import com.ddd.domain.order.valueobjects.Quantity;
import lombok.*;

import java.math.BigDecimal;
import java.util.Currency;

@Data
@Builder
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor
public class OrderItem {
    private OrderId orderId;
    private ProductId productId;
    private Money unitPrice;
    private Quantity quantity;
    private Discount discount;

    public static OrderItem create(OrderId orderId, ProductId productId,
                                   Quantity quantity, Money unitPrice, Discount discount) {
        if(quantity.isZero()) {
            throw new IllegalArgumentException("Quantity must be > 0");
        }
        return OrderItem.builder()
                .orderId(orderId)
                .productId(productId)
                .quantity(quantity)
                .unitPrice(unitPrice)
                .discount(discount)
                .build();
    }

    public Money total() {
         BigDecimal totalLine = (unitPrice.value().multiply(new BigDecimal(quantity.value())))
                .multiply(new BigDecimal(1 - (discount.value() / 100)));
         return new Money(totalLine, Currency.getInstance("EUR"));
    }
}
