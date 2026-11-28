package com.javatechie.spring_transaction.repository;

import com.javatechie.spring_transaction.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<Product, Integer> {
}
