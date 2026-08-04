package com.aruvi.aruvibackend.dto.sale;

import com.aruvi.aruvibackend.enums.PaymentMethod;
import com.aruvi.aruvibackend.enums.SaleSource;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class SaleResponse {

    private Long id;

    private String customerName;

    private String phoneNumber;

    private BigDecimal totalAmount;

    private PaymentMethod paymentMethod;

    private SaleSource source;

    private String notes;

    private LocalDateTime saleDate;

    private List<SaleItemResponse> items;
}