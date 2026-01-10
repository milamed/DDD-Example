package com.ddd.provider.repository;

import com.ddd.provider.entity.CustomerEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CustomerRepository extends MongoRepository<CustomerEntity, UUID> {
}
