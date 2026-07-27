package com.aruvi.aruvibackend.mapper;

import com.aruvi.aruvibackend.dto.ProductRequest;
import com.aruvi.aruvibackend.dto.ProductResponse;
import com.aruvi.aruvibackend.entity.Product;

public class ProductMapper {

    public static Product toEntity(ProductRequest request) {

        Product product = new Product();

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setCategory(request.getCategory());
        product.setBrand(request.getBrand());
        product.setMrp(request.getMrp());
        product.setSellingPrice(request.getSellingPrice());
        product.setStock(request.getStock());
        product.setWeight(request.getWeight());
        product.setIsActive(true);

        return product;
    }

    public static ProductResponse toResponse(Product product) {

        ProductResponse response = new ProductResponse();

        response.setId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setCategory(product.getCategory());
        response.setBrand(product.getBrand());
        response.setMrp(product.getMrp());
        response.setSellingPrice(product.getSellingPrice());
        response.setStock(product.getStock());
        response.setWeight(product.getWeight());
        response.setImageUrl(product.getImageUrl());
        response.setIsActive(product.getIsActive());

        return response;
    }
}