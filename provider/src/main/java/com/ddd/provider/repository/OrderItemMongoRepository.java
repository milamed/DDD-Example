package com.ddd.provider.repository;

import com.ddd.provider.entity.OrderItemEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface OrderItemMongoRepository extends MongoRepository<OrderItemEntity, UUID> {
    void deleteByOrderId(UUID orderId);
    List<OrderItemEntity> findByOrderId(UUID orderId);
}
