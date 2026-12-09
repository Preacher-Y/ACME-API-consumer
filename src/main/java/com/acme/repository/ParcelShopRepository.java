package com.acme.repository;

import com.acme.model.ParcelShop;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ParcelShopRepository extends MongoRepository<ParcelShop, String> {
}
