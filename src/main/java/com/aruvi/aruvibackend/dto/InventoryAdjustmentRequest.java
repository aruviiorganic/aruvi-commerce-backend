package com.aruvi.aruvibackend.dto;

import com.aruvi.aruvibackend.inventory.InventoryTransactionType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InventoryAdjustmentRequest {

    @NotNull
    private Long productId;

    @NotNull
    private Integer quantity;

    @NotNull
    private InventoryTransactionType type;

    private String reason;

}