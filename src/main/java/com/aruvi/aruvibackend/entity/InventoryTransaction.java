package com.aruvi.aruvibackend.entity;

import com.aruvi.aruvibackend.inventory.InventoryTransactionType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "inventory_transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    private Integer quantity;

    @Enumerated(EnumType.STRING)
    private InventoryTransactionType type;

    private String reason;

    private Integer stockBefore;

    private Integer stockAfter;

    private LocalDateTime createdAt;

}