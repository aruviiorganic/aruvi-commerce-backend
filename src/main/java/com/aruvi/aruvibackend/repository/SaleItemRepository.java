package com.aruvi.aruvibackend.repository;

import com.aruvi.aruvibackend.entity.SaleItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleItemRepository
        extends JpaRepository<SaleItem, Long> {
}