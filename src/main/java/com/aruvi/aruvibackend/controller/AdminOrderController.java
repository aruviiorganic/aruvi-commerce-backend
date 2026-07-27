package com.aruvi.aruvibackend.controller;

import com.aruvi.aruvibackend.dto.OrderResponse;
import com.aruvi.aruvibackend.dto.UpdateOrderStatusRequest;
import com.aruvi.aruvibackend.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/orders")
public class AdminOrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping
    public List<OrderResponse> getAllOrders() {
        return orderService.getAllOrders();
    }

    @PutMapping("/{id}/status")
    public OrderResponse updateOrderStatus(
            @PathVariable Long id,
            @RequestBody UpdateOrderStatusRequest request) {

        return orderService.updateOrderStatus(id, request.getStatus());
    }
}