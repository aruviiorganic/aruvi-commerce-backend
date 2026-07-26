package com.aruvi.aruvibackend.mapper;

import com.aruvi.aruvibackend.dto.ProductRequest;
import com.aruvi.aruvibackend.dto.ProductResponse;
import com.aruvi.aruvibackend.entity.Product;

public class ProductMapper {

    public static Product toEntity(ProductRequest request) {

        Product product = new Product();

        product.setName(request.getName());
        product.setCategory(request.getCategory());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());

        return product;
    }

    public static ProductResponse toResponse(Product product) {

        ProductResponse response = new ProductResponse();

        response.setId(product.getId());
        response.setName(product.getName());
        response.setCategory(product.getCategory());
        response.setPrice(product.getPrice());
        response.setStockQuantity(product.getStockQuantity());

        return response;
    }
}