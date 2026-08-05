package com.aruvi.aruvibackend.controller;

import com.aruvi.aruvibackend.dto.InventoryAdjustmentRequest;
import com.aruvi.aruvibackend.dto.InventoryHistoryResponse;
import com.aruvi.aruvibackend.dto.InventoryResponse;
import com.aruvi.aruvibackend.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(
            InventoryService inventoryService
    ) {
        this.inventoryService = inventoryService;
    }

    @GetMapping
    public List<InventoryResponse> getInventory() {

        return inventoryService.getInventory();

    }

    @GetMapping("/history")
    public List<InventoryHistoryResponse> history() {

        return inventoryService.getHistory();

    }

    @PostMapping("/adjust")
    public ResponseEntity<Void> adjustStock(

            @Valid

            @RequestBody

            InventoryAdjustmentRequest request

    ) {

        inventoryService.adjustStock(request);

        return ResponseEntity.ok().build();

    }

}