package com.aruvi.aruvibackend.repository;

import com.aruvi.aruvibackend.entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleRepository
        extends JpaRepository<Sale, Long> {

}