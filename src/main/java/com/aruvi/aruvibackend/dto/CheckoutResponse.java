package com.aruvi.aruvibackend.dto;

import com.aruvi.aruvibackend.enums.OrderStatus;
import com.aruvi.aruvibackend.enums.PaymentMethod;
import com.aruvi.aruvibackend.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CheckoutResponse {

    private Long orderId;

    private Long paymentId;

    private OrderStatus orderStatus;

    private PaymentStatus paymentStatus;

    private PaymentMethod paymentMethod;

    private Double totalAmount;

    private String message;
}