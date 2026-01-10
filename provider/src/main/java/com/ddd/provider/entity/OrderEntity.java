package com.ddd.provider.entity;

import com.ddd.domain.order.valueobjects.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "orders")
public class OrderEntity {

    @Id
    private UUID id;
    @CreatedDate
    private LocalDateTime creationDate;
    private UUID customerId;

    @Builder.Default
    private List<OrderItemEntity> items = new ArrayList<>();
    private OrderStatus status;
}
