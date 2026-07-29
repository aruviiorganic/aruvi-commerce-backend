package com.aruvi.aruvibackend.mapper;

import com.aruvi.aruvibackend.dto.OrderItemResponse;
import com.aruvi.aruvibackend.dto.OrderResponse;
import com.aruvi.aruvibackend.entity.Order;

public class OrderMapper {

    public static OrderResponse toResponse(Order order) {

        return new OrderResponse(
                order.getId(),

                order.getPayment() != null
                        ? order.getPayment().getId()
                        : null,

                order.getOrderDate(),

                order.getStatus(),

                order.getTotalAmount(),

                order.getOrderItems().stream()
                        .map(item -> new OrderItemResponse(
                                item.getProduct().getId(),
                                item.getProduct().getName(),
                                item.getQuantity(),
                                item.getPrice(),
                                item.getPrice() * item.getQuantity()
                        ))
                        .toList()
        );
    }
}