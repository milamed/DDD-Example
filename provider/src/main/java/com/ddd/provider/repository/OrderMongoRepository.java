package com.ddd.provider.repository;

import com.ddd.provider.entity.OrderEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface OrderMongoRepository extends MongoRepository<OrderEntity, UUID> {
}
