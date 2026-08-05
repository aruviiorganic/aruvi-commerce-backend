package com.aruvi.aruvibackend.service;

import com.aruvi.aruvibackend.dto.InventoryAdjustmentRequest;
import com.aruvi.aruvibackend.dto.InventoryHistoryResponse;
import com.aruvi.aruvibackend.dto.InventoryResponse;
import com.aruvi.aruvibackend.entity.InventoryTransaction;
import com.aruvi.aruvibackend.entity.Product;
import com.aruvi.aruvibackend.exception.InsufficientStockException;
import com.aruvi.aruvibackend.exception.ProductNotFoundException;
import com.aruvi.aruvibackend.inventory.InventoryTransactionType;
import com.aruvi.aruvibackend.repository.InventoryTransactionRepository;
import com.aruvi.aruvibackend.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InventoryService {

    private final ProductRepository productRepository;
    private final InventoryTransactionRepository inventoryTransactionRepository;

    public InventoryService(
            ProductRepository productRepository,
            InventoryTransactionRepository inventoryTransactionRepository
    ) {
        this.productRepository = productRepository;
        this.inventoryTransactionRepository = inventoryTransactionRepository;
    }

    @Transactional
    public void adjustStock(
            Long productId,
            int quantityChange,
            InventoryTransactionType type,
            String reason
    ) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new ProductNotFoundException(productId)
                );

        int stockBefore = product.getStock();

        int stockAfter = stockBefore + quantityChange;

        if (stockAfter < 0) {
            throw new InsufficientStockException(
                    product.getName()
            );
        }

        product.setStock(stockAfter);

        productRepository.save(product);

        InventoryTransaction transaction =
                InventoryTransaction.builder()
                        .product(product)
                        .quantity(quantityChange)
                        .type(type)
                        .reason(reason)
                        .stockBefore(stockBefore)
                        .stockAfter(stockAfter)
                        .createdAt(LocalDateTime.now())
                        .build();

        inventoryTransactionRepository.save(transaction);

    }

    public void reduceStock(
            Product product,
            int quantity
    ) {

        adjustStock(
                product.getId(),
                -quantity,
                InventoryTransactionType.SALE,
                "Sale"
        );

    }

    @Transactional
    public List<InventoryResponse> getInventory() {

        return productRepository
                .findAll()
                .stream()
                .map(product ->

                        InventoryResponse.builder()

                                .productId(product.getId())

                                .productName(product.getName())

                                .category(product.getCategory())

                                .currentStock(product.getStock())

                                .minimumStock(product.getMinimumStock())

                                .active(product.getIsActive())
                                .status(

                                        product.getStock() == 0

                                                ? "OUT_OF_STOCK"

                                                : product.getStock() <= product.getMinimumStock()

                                                ? "LOW_STOCK"

                                                : "HEALTHY"

                                )

                                .build()


                )

                .toList();

    }

    @Transactional
    public List<InventoryHistoryResponse> getHistory() {

        return inventoryTransactionRepository
                .findAll(
                        Sort.by(
                                Sort.Direction.DESC,
                                "createdAt"
                        )
                )
                .stream()
                .map(transaction ->

                        InventoryHistoryResponse.builder()

                                .id(transaction.getId())

                                .productName(
                                        transaction
                                                .getProduct()
                                                .getName()
                                )

                                .quantity(
                                        transaction.getQuantity()
                                )

                                .type(
                                        transaction.getType()
                                )

                                .reason(
                                        transaction.getReason()
                                )

                                .stockBefore(
                                        transaction.getStockBefore()
                                )

                                .stockAfter(
                                        transaction.getStockAfter()
                                )

                                .createdAt(
                                        transaction.getCreatedAt()
                                )

                                .build()

                )

                .toList();

    }

    @Transactional
    public void adjustStock(
            InventoryAdjustmentRequest request
    ) {

        adjustStock(

                request.getProductId(),

                request.getQuantity(),

                request.getType(),

                request.getReason()

        );

    }

}