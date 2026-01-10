package com.ddd.provider.mapper;

import com.ddd.domain.customer.valueobjects.CustomerId;
import com.ddd.domain.order.aggregate.Order;
import com.ddd.domain.order.entity.OrderItem;
import com.ddd.domain.order.valueobjects.OrderId;
import com.ddd.provider.entity.OrderEntity;
import com.ddd.provider.entity.OrderItemEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.UUID;

@Mapper
public interface OrderMapper {
    OrderMapper INSTANCE = Mappers.getMapper(OrderMapper.class);
    
    OrderItemMapper itemMapper = Mappers.getMapper(OrderItemMapper.class);

    // =========================
    // Domain -> Persistence
    // =========================

    @Mapping(target = "id", source = "orderId")
    @Mapping(target = "customerId", source = "customerId")
    @Mapping(target = "creationDate", source = "creationDate")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "items", source = "items")
    OrderEntity toEntity(Order domain);

    // =========================
    // Persistence -> Domain
    // =========================

    @Mapping(target = "orderId", source = "id")
    @Mapping(target = "customerId", source = "customerId")
    @Mapping(target = "creationDate", source = "creationDate")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "items", source = "items")
    Order toDomain(OrderEntity entity);

    // =========================
    // List mappings
    // =========================

    default List<OrderItemEntity> mapItemsToEntities(List<OrderItem> items) {
        if (items == null) {
            return null;
        }
        return items.stream()
                .map(itemMapper::toEntity)
                .toList();
    }

    default List<OrderItem> mapItemsToDomain(List<OrderItemEntity> items) {
        if (items == null) {
            return null;
        }
        return items.stream()
                .map(itemMapper::toDomain)
                .toList();
    }

    // =========================
    // Value Object mappings
    // =========================

    // --- OrderId ---
    default UUID map(OrderId value) {
        return value.value();
    }

    default OrderId mapOrderId(UUID value) {
        return new OrderId(value);
    }

    // --- CustomerId ---
    default UUID mapCustomerIdToUuid(CustomerId value) {
        return value.value();
    }

    default CustomerId mapCustomerId(UUID value) {
        return new CustomerId(value);
    }

}
