package com.aruvi.aruvibackend.service;

import com.aruvi.aruvibackend.dto.UpdateCartRequest;
import com.aruvi.aruvibackend.entity.Cart;
import com.aruvi.aruvibackend.entity.CartItem;
import com.aruvi.aruvibackend.entity.Product;
import com.aruvi.aruvibackend.entity.User;
import com.aruvi.aruvibackend.dto.AddToCartRequest;
import com.aruvi.aruvibackend.repository.CartItemRepository;
import com.aruvi.aruvibackend.repository.CartRepository;
import com.aruvi.aruvibackend.repository.ProductRepository;
import com.aruvi.aruvibackend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.aruvi.aruvibackend.dto.CartItemResponse;
import com.aruvi.aruvibackend.dto.CartResponse;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public void addToCart(AddToCartRequest request, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                });

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        CartItem cartItem = cartItemRepository.findByCartAndProduct(cart, product)
                .orElse(null);

        if (cartItem != null) {

            cartItem.setQuantity(cartItem.getQuantity() + request.getQuantity());

        } else {

            cartItem = new CartItem();
            cartItem.setCart(cart);
            cartItem.setProduct(product);
            cartItem.setQuantity(request.getQuantity());

        }

        cartItemRepository.save(cartItem);
    }
    public CartResponse getCart(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        List<CartItemResponse> items = new ArrayList<>();
        double grandTotal = 0;

        for (CartItem cartItem : cart.getCartItems()) {

            double total = cartItem.getQuantity() * cartItem.getProduct().getSellingPrice();

            grandTotal += total;

            items.add(new CartItemResponse(
                    cartItem.getProduct().getId(),
                    cartItem.getProduct().getName(),
                    cartItem.getQuantity(),
                    cartItem.getProduct().getSellingPrice(),
                    total
            ));
        }

        return new CartResponse(items, grandTotal);
    }

    public void updateCart(UpdateCartRequest request, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        CartItem cartItem = cartItemRepository
                .findByCartAndProduct(
                        cart,
                        productRepository.findById(request.getProductId())
                                .orElseThrow(() -> new RuntimeException("Product not found"))
                )
                .orElseThrow(() -> new RuntimeException("Item not found in cart"));

        cartItem.setQuantity(request.getQuantity());

        cartItemRepository.save(cartItem);
    }

    public void removeFromCart(Long productId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        CartItem cartItem = cartItemRepository
                .findByCartAndProduct(cart, product)
                .orElseThrow(() -> new RuntimeException("Item not found in cart"));

        cartItemRepository.delete(cartItem);
    }

}