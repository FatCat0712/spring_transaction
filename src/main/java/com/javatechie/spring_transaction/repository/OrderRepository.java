package com.javatechie.spring_transaction.repository;

import com.javatechie.spring_transaction.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Integer> {
}
