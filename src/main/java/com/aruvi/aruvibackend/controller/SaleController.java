package com.aruvi.aruvibackend.controller;

import com.aruvi.aruvibackend.dto.sale.CreateSaleRequest;
import com.aruvi.aruvibackend.dto.sale.SaleResponse;
import com.aruvi.aruvibackend.service.SaleService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/sales")
public class SaleController {

    private final SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }

    @PostMapping
    public ResponseEntity<SaleResponse> createSale(
            @Valid @RequestBody CreateSaleRequest request
    ) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(saleService.createSale(request));
    }

    @GetMapping
    public ResponseEntity<Page<SaleResponse>> getSales(
            Pageable pageable
    ) {

        return ResponseEntity.ok(
                saleService.getSales(pageable)
        );
    }
}