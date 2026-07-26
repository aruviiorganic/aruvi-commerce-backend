package com.aruvi.aruvibackend.repository;

import com.aruvi.aruvibackend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}