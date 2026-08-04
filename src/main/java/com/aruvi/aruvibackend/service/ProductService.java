package com.aruvi.aruvibackend.service;

import com.aruvi.aruvibackend.dto.ProductRequest;
import com.aruvi.aruvibackend.dto.ProductResponse;
import com.aruvi.aruvibackend.entity.Product;
import com.aruvi.aruvibackend.exception.ProductNotFoundException;
import com.aruvi.aruvibackend.mapper.ProductMapper;
import com.aruvi.aruvibackend.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Create Product
    public ProductResponse saveProduct(ProductRequest request) {

        Product product = ProductMapper.toEntity(request);

        Product savedProduct = productRepository.save(product);

        return ProductMapper.toResponse(savedProduct);
    }

    // Get All Products
    public Page<Product> getAllProducts(int page,
                                        int size,
                                        String sortBy,
                                        String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        return productRepository.findAll(PageRequest.of(page, size, sort));
    }

    // Get Product By Id
    public Product getProductById(Long id) {

        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    // Update Product
    public Product updateProduct(Long id, Product updatedProduct) {

        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        existingProduct.setName(updatedProduct.getName());
        existingProduct.setDescription(updatedProduct.getDescription());
        existingProduct.setCategory(updatedProduct.getCategory());
        existingProduct.setBrand(updatedProduct.getBrand());
        existingProduct.setMrp(updatedProduct.getMrp());
        existingProduct.setSellingPrice(updatedProduct.getSellingPrice());
        existingProduct.setStock(updatedProduct.getStock());
        existingProduct.setWeight(updatedProduct.getWeight());
        existingProduct.setImageUrl(updatedProduct.getImageUrl());
        existingProduct.setIsActive(updatedProduct.getIsActive());

        Product savedProduct = productRepository.save(existingProduct);

        return savedProduct;
    }

    // Delete Product
    public void deleteProduct(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setIsActive(false);

        productRepository.save(product);
    }

    // Search Product
    public List<Product> searchProducts(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    // Get Products By Category
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategoryIgnoreCase(category);
    }
}