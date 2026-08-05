package com.aruvi.aruvibackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "products")
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    private String category;

    private String brand;

    private Double mrp;

    private Double sellingPrice;

    private Integer stock;

    private Double weight;

    private String imageUrl;

    private Boolean isActive;

    @Column(nullable = false)
    @Builder.Default
    private Integer minimumStock = 20;

}