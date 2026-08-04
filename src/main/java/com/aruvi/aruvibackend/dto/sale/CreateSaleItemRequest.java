package com.aruvi.aruvibackend.dto.sale;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateSaleItemRequest {

    private Long productId;

    private Integer quantity;

    private BigDecimal sellingPrice;
}