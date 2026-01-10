package com.ddd.application.service;

import com.ddd.application.port.CreateNewOrderUseCase;
import com.ddd.application.port.FindOrderByIdUseCase;
import com.ddd.application.port.command.CreateOrderCommand;
import com.ddd.domain.customer.valueobjects.CustomerId;
import com.ddd.domain.order.aggregate.Order;
import com.ddd.domain.order.valueobjects.OrderId;
import com.ddd.domain.port.spi.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService implements FindOrderByIdUseCase, CreateNewOrderUseCase {

    private final OrderRepository orderRepository;
    // private final CustomerRepository customerRepository;
    @Override
    public Optional<Order> findById(UUID orderId) {
        return orderRepository.findById(new OrderId(orderId));
    }

    @Override
    public Order create(CreateOrderCommand createOrderCommand) {
        // we can validate the existing of Customer
        Order order = Order.create(new CustomerId(createOrderCommand.customerId()));
        return orderRepository.save(order);
    }
}
