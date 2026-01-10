package com.ddd.provider.adapter;

import com.ddd.domain.order.aggregate.Order;
import com.ddd.domain.port.spi.OrderRepository;
import com.ddd.domain.order.valueobjects.OrderId;
import com.ddd.provider.entity.OrderEntity;
import com.ddd.provider.mapper.OrderMapper;
import com.ddd.provider.repository.OrderMongoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderPersistenceAdapter implements OrderRepository {

    private final OrderMongoRepository orderMongoRepository;

    @Override
    @Transactional
    public Order save(Order order) {

        log.info("Saving order: {}", order.getOrderId().value());
        OrderEntity entity = OrderMapper.INSTANCE.toEntity(order);
        orderMongoRepository.save(entity);
        return order;
    }

    @Override
    public Optional<Order> findById(OrderId orderId) {
        return orderMongoRepository.findById(orderId.value())
                .map(OrderMapper.INSTANCE::toDomain);
    }

    @Override
    public List<Order> findAll() {
        return orderMongoRepository.findAll()
                .stream()
                .map(OrderMapper.INSTANCE::toDomain)
                .toList();
    }

}
