package com.example.demo_buoi6.repository;

import com.example.demo_buoi6.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
