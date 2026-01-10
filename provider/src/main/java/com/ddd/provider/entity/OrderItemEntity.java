package com.ddd.provider.entity;

import com.ddd.domain.shared.valueobjects.Money;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "order_items")
public class OrderItemEntity {

    @Id
    private UUID id;
    private UUID orderId;
    private UUID productId;
    private Money unitPrice;
    private int quantity;
    private Double discount;
}
