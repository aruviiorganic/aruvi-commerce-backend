package com.aruvi.aruvibackend.repository;

import com.aruvi.aruvibackend.entity.Cart;
import com.aruvi.aruvibackend.entity.CartItem;
import com.aruvi.aruvibackend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    Optional<CartItem> findByCartAndProduct(Cart cart, Product product);

}