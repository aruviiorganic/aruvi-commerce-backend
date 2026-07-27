package com.aruvi.aruvibackend.repository;

import com.aruvi.aruvibackend.entity.Cart;
import com.aruvi.aruvibackend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {

    Optional<Cart> findByUser(User user);

}