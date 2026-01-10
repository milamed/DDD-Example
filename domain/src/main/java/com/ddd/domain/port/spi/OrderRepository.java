package com.ddd.domain.port.spi;

import com.ddd.domain.order.aggregate.Order;
import com.ddd.domain.order.valueobjects.OrderId;

import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    Order save(Order order);
    Optional<Order> findById(OrderId orderId);
    List<Order> findAll();
}
