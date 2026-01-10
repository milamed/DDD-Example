package com.ddd.application.port;

import com.ddd.application.port.command.CreateOrderCommand;
import com.ddd.domain.order.aggregate.Order;

public interface CreateNewOrderUseCase {
    Order create(CreateOrderCommand createOrderCommand);
}
