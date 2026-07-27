package com.aruvi.aruvibackend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class CartResponse {

    private List<CartItemResponse> items;

    private Double grandTotal;
}