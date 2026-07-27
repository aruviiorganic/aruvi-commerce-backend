package com.aruvi.aruvibackend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductResponse {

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