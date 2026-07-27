package com.aruvi.aruvibackend.repository;

import com.aruvi.aruvibackend.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}