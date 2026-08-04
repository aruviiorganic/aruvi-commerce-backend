package com.aruvi.aruvibackend.dto.sale;

import com.aruvi.aruvibackend.enums.PaymentMethod;
import com.aruvi.aruvibackend.enums.SaleSource;
import lombok.Data;

import java.util.List;

@Data
public class CreateSaleRequest {

    private String customerName;

    private String phoneNumber;

    private PaymentMethod paymentMethod;

    private SaleSource source;

    private String notes;

    private List<CreateSaleItemRequest> items;
}