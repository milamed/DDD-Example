package com.ddd.provider.mapper;

import com.ddd.domain.order.entity.OrderItem;
import com.ddd.domain.order.valueobjects.Discount;
import com.ddd.domain.order.valueobjects.OrderId;
import com.ddd.domain.order.valueobjects.Quantity;
import com.ddd.domain.product.valueobjects.ProductId;
import com.ddd.provider.entity.OrderItemEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.UUID;

@Mapper
public interface OrderItemMapper {

    OrderItemMapper INSTANCE = Mappers.getMapper(OrderItemMapper.class);


    // =========================
    // Domain -> Persistence
    // =========================

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "orderId", source = "orderId")
    @Mapping(target = "productId", source = "productId")
    @Mapping(target = "quantity", source = "quantity")
    @Mapping(target = "discount", source = "discount")
    OrderItemEntity toEntity(OrderItem domain);

    // =========================
    // Persistence -> Domain
    // =========================

    @Mapping(target = "orderId", source = "orderId")
    @Mapping(target = "productId", source = "productId")
    @Mapping(target = "quantity", source = "quantity")
    @Mapping(target = "discount", source = "discount")
    OrderItem toDomain(OrderItemEntity entity);

    // =========================
    // Value Object mappings
    // =========================

    // --- OrderId ---
    default UUID map(OrderId value) {
        return value.value();
    }

    default OrderId map(UUID value) {
        return new OrderId(value);
    }

    // --- ProductId ---
    default UUID map(ProductId value) {
        return value.value();
    }

    default ProductId mapProductId(UUID value) {
        return new ProductId(value);
    }

    // --- Quantity ---
    default int map(Quantity value) {
        return value.value();
    }

    default Quantity map(int value) {
        return new Quantity(value);
    }

    // --- Discount ---
    default Double map(Discount value) {
        return value.value();
    }

    default Discount map(Double value) {
        return new Discount(value);
    }
}
