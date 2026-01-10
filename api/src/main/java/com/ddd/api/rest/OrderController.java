package com.ddd.api.rest;


import com.ddd.application.port.CreateNewOrderUseCase;
import com.ddd.application.port.FindOrderByIdUseCase;
import com.ddd.application.port.command.CreateOrderCommand;
import com.ddd.domain.order.aggregate.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {

    private final FindOrderByIdUseCase findOrderByIdUseCase;
    private final CreateNewOrderUseCase createNewOrderUseCase;
    @GetMapping("/{orderId}")
    public ResponseEntity<Order> findById(@PathVariable UUID orderId){
        Optional<Order> order = findOrderByIdUseCase.findById(orderId);
        return order.map(o -> new ResponseEntity(order, HttpStatus.OK))
                .orElse(new ResponseEntity("Order not found", HttpStatus.NOT_FOUND));
    }

    @PostMapping
    public ResponseEntity<Order> create(@RequestBody CreateOrderCommand createOrderCommand) {
        Order createdOrder = createNewOrderUseCase.create(createOrderCommand);
        return new ResponseEntity<>(createdOrder, HttpStatus.CREATED);
    }
}
