package com.aruvi.aruvibackend.service;

import com.aruvi.aruvibackend.entity.Product;
import com.aruvi.aruvibackend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final ProductRepository productRepository;

    public void reduceStock(Product product, Integer quantity) {

        if (product.getStock() < quantity) {
            throw new RuntimeException(product.getName() + " is out of stock");
        }

        product.setStock(product.getStock() - quantity);

        productRepository.save(product);
    }

    public void restoreStock(Product product, Integer quantity) {

        product.setStock(product.getStock() + quantity);

        productRepository.save(product);
    }
}