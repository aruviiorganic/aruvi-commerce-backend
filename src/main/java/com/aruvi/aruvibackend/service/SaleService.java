package com.aruvi.aruvibackend.service;

import com.aruvi.aruvibackend.dto.sale.CreateSaleItemRequest;
import com.aruvi.aruvibackend.dto.sale.CreateSaleRequest;
import com.aruvi.aruvibackend.dto.sale.SaleItemResponse;
import com.aruvi.aruvibackend.dto.sale.SaleResponse;
import com.aruvi.aruvibackend.entity.Product;
import com.aruvi.aruvibackend.entity.Sale;
import com.aruvi.aruvibackend.entity.SaleItem;
import com.aruvi.aruvibackend.repository.ProductRepository;
import com.aruvi.aruvibackend.repository.SaleRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.aruvi.aruvibackend.inventory.InventoryTransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class SaleService {


    private final SaleRepository saleRepository;
    private final ProductRepository productRepository;
    private final InventoryService inventoryService;

    public SaleService(
            SaleRepository saleRepository,
            ProductRepository productRepository,
            InventoryService inventoryService
    ) {
        this.saleRepository = saleRepository;
        this.productRepository = productRepository;
        this.inventoryService = inventoryService;
    }

    @Transactional
    public SaleResponse createSale(
            CreateSaleRequest request
    ) {

        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new RuntimeException("Sale must contain at least one product.");
        }

        Sale sale = Sale.builder()
                .customerName(request.getCustomerName())
                .phoneNumber(request.getPhoneNumber())
                .paymentMethod(request.getPaymentMethod())
                .source(request.getSource())
                .notes(request.getNotes())
                .saleDate(LocalDateTime.now())
                .totalAmount(BigDecimal.ZERO)
                .build();

        BigDecimal grandTotal = BigDecimal.ZERO;

        List<SaleItem> saleItems = new ArrayList<>();

        for (CreateSaleItemRequest itemRequest : request.getItems()) {

            Product product = productRepository.findById(
                    itemRequest.getProductId()
            ).orElseThrow(() ->
                    new RuntimeException("Product not found")
            );

            if (!product.getIsActive()) {
                throw new RuntimeException(
                        product.getName() + " is inactive"
                );
            }
            if (itemRequest.getQuantity() <= 0) {
                throw new RuntimeException("Quantity must be greater than zero.");
            }
            if (itemRequest.getSellingPrice().compareTo(BigDecimal.ZERO) <= 0) {
                throw new RuntimeException("Selling price must be greater than zero.");
            }

            inventoryService.adjustStock(
                    product.getId(),
                    -itemRequest.getQuantity(),
                    InventoryTransactionType.SALE,
                    "Offline Sale"
            );

            BigDecimal lineTotal =
                    itemRequest.getSellingPrice().multiply(
                            BigDecimal.valueOf(
                                    itemRequest.getQuantity()
                            )
                    );

            grandTotal = grandTotal.add(lineTotal);

            SaleItem saleItem = SaleItem.builder()
                    .sale(sale)
                    .product(product)
                    .quantity(itemRequest.getQuantity())
                    .sellingPrice(itemRequest.getSellingPrice())
                    .total(lineTotal)
                    .build();

            saleItems.add(saleItem);
        }

        sale.setItems(saleItems);
        sale.setTotalAmount(grandTotal);

        Sale savedSale = saleRepository.save(sale);
        return SaleResponse.builder()
                .id(savedSale.getId())
                .customerName(savedSale.getCustomerName())
                .phoneNumber(savedSale.getPhoneNumber())
                .paymentMethod(savedSale.getPaymentMethod())
                .source(savedSale.getSource())
                .notes(savedSale.getNotes())
                .saleDate(savedSale.getSaleDate())
                .totalAmount(savedSale.getTotalAmount())
                .items(
                        savedSale.getItems()
                                .stream()
                                .map(item -> SaleItemResponse.builder()
                                        .productId(item.getProduct().getId())
                                        .productName(item.getProduct().getName())
                                        .quantity(item.getQuantity())
                                        .sellingPrice(item.getSellingPrice())
                                        .total(item.getTotal())
                                        .build())
                                .toList()
                )
                .build();
    }

    public Page<SaleResponse> getSales(
            Pageable pageable
    ) {

        return saleRepository.findAll(pageable)
                .map(sale -> SaleResponse.builder()
                        .id(sale.getId())
                        .customerName(sale.getCustomerName())
                        .phoneNumber(sale.getPhoneNumber())
                        .paymentMethod(sale.getPaymentMethod())
                        .source(sale.getSource())
                        .notes(sale.getNotes())
                        .saleDate(sale.getSaleDate())
                        .totalAmount(sale.getTotalAmount())
                        .items(
                                sale.getItems()
                                        .stream()
                                        .map(item -> SaleItemResponse.builder()
                                                .productId(item.getProduct().getId())
                                                .productName(item.getProduct().getName())
                                                .quantity(item.getQuantity())
                                                .sellingPrice(item.getSellingPrice())
                                                .total(item.getTotal())
                                                .build())
                                        .toList()
                        )
                        .build());
    }
}