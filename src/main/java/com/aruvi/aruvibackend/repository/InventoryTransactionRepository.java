package com.aruvi.aruvibackend.repository;

import com.aruvi.aruvibackend.entity.InventoryTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryTransactionRepository
        extends JpaRepository<
        InventoryTransaction,
        Long> {

}