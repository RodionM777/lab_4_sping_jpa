package com.example.lab4.repository;

import com.example.lab4.entity.Product;
import com.example.lab4.entity.Store;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {
    // Query elements by associated category (Store)
    List<Product> findAllByStore(Store store);
}