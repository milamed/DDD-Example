package com.ddd.application.port;

import com.ddd.domain.order.aggregate.Order;

import java.util.Optional;
import java.util.UUID;

public interface FindOrderByIdUseCase {
    Optional<Order> findById(UUID orderId);
}
