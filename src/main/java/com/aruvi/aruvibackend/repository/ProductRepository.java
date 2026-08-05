package com.aruvi.aruvibackend.repository;

import com.aruvi.aruvibackend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;

public interface ProductRepository extends JpaRepository<Product, Long>, PagingAndSortingRepository<Product, Long> {
    List<Product> findByNameContainingIgnoreCase(String name);
    List<Product> findByCategoryIgnoreCase(String category);

    long countByIsActiveTrue();

    long countByStockLessThanEqual(Integer stock);

    long countByStock(Integer stock);
}