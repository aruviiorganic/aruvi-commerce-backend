package com.aruvi.aruvibackend.dto;

import com.aruvi.aruvibackend.inventory.InventoryTransactionType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class InventoryHistoryResponse {

    private Long id;

    private String productName;

    private Integer quantity;

    private InventoryTransactionType type;

    private String reason;

    private Integer stockBefore;

    private Integer stockAfter;

    private LocalDateTime createdAt;

}