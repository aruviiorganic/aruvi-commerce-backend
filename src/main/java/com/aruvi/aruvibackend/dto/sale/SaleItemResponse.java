package com.aruvi.aruvibackend.dto.sale;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class SaleItemResponse {

    private Long productId;

    private String productName;

    private Integer quantity;

    private BigDecimal sellingPrice;

    private BigDecimal total;
}