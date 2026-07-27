package com.aruvi.aruvibackend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateRazorpayOrderResponse {

    private Long paymentId;

    private String razorpayOrderId;

    private String key;

    private Long amount;

    private String currency;
}