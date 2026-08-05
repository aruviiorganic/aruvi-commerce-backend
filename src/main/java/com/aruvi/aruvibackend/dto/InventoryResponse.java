package com.aruvi.aruvibackend.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class InventoryResponse {

    private Long productId;

    private String productName;

    private String category;

    private Integer currentStock;

    private Integer minimumStock;

    private Boolean active;

    private String status;

}