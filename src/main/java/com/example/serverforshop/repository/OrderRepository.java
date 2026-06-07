package com.example.serverforshop.repository;

import com.example.serverforshop.domen.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
