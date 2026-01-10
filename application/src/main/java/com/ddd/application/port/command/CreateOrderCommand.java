package com.ddd.application.port.command;

import java.util.UUID;

public record CreateOrderCommand(UUID customerId) {
}
