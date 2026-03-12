package com.example.leminhhuy_j2ee_b5.repository;

import com.example.leminhhuy_j2ee_b5.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {
}


