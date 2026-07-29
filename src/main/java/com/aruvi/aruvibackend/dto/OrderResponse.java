package com.aruvi.aruvibackend.dto;

import com.aruvi.aruvibackend.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
public class OrderResponse {

    private Long orderId;

    private Long paymentId;

    private LocalDateTime orderDate;

    private OrderStatus status;

    private Double totalAmount;

    private List<OrderItemResponse> items;
}