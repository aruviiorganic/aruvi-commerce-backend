package com.aruvi.aruvibackend.entity;

import jakarta.persistence.*;
import lombok.Data;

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

}