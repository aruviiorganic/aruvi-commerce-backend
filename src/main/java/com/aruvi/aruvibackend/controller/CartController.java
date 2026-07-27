package com.aruvi.aruvibackend.controller;

import com.aruvi.aruvibackend.dto.AddToCartRequest;
import com.aruvi.aruvibackend.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.aruvi.aruvibackend.dto.CartResponse;
import com.aruvi.aruvibackend.dto.UpdateCartRequest;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public String addToCart(@Valid @RequestBody AddToCartRequest request,
                            Authentication authentication) {

        cartService.addToCart(request, authentication.getName());

        return "Product added to cart successfully";
    }

    @GetMapping
    public CartResponse getCart(Authentication authentication) {

        return cartService.getCart(authentication.getName());

    }

    @PutMapping("/update")
    public String updateCart(@Valid @RequestBody UpdateCartRequest request,
                             Authentication authentication) {

        cartService.updateCart(request, authentication.getName());

        return "Cart updated successfully";
    }

    @DeleteMapping("/remove/{productId}")
    public String removeFromCart(@PathVariable Long productId,
                                 Authentication authentication) {

        cartService.removeFromCart(productId, authentication.getName());

        return "Product removed from cart successfully";
    }
}