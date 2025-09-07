package com.example.brokage.repository;

import com.example.brokage.entity.Order;
import com.example.brokage.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByCustomerAndCreateDateBetween(Customer customer, LocalDateTime start, LocalDateTime end);
    List<Order> findByCreateDateBetween(LocalDateTime start, LocalDateTime end);
}
