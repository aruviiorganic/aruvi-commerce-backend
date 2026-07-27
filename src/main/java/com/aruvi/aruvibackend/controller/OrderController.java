package com.aruvi.aruvibackend.controller;

import com.aruvi.aruvibackend.dto.OrderResponse;
import com.aruvi.aruvibackend.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/place")
    public OrderResponse placeOrder(Authentication authentication) {

        return orderService.placeOrder(authentication.getName());
    }
    @GetMapping
    public List<OrderResponse> getMyOrders(Authentication authentication) {
        return orderService.getMyOrders(authentication.getName());
    }

    @GetMapping("/{id}")
    public OrderResponse getOrderById(@PathVariable Long id,
                                      Authentication authentication) {

        return orderService.getOrderById(id, authentication.getName());
    }
    @PutMapping("/{id}/cancel")
    public OrderResponse cancelOrder(@PathVariable Long id,
                                     Authentication authentication) {

        return orderService.cancelOrder(id, authentication.getName());
    }

}