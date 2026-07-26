package com.aruvi.aruvibackend.controller;

import com.aruvi.aruvibackend.dto.ProductResponse;
import com.aruvi.aruvibackend.entity.Product;
import com.aruvi.aruvibackend.service.ProductService;
import jakarta.annotation.PostConstruct;
import org.springframework.web.bind.annotation.*;
import com.aruvi.aruvibackend.dto.ProductRequest;
import com.aruvi.aruvibackend.dto.ProductResponse;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @PostConstruct
    public void init() {
        System.out.println(">>> ProductController Loaded <<<");
    }

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ProductResponse saveProduct(@Valid @RequestBody ProductRequest request) {
        return productService.saveProduct(request);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,
                                 @RequestBody Product product) {

        return productService.updateProduct(id, product);
    }
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {

        productService.deleteProduct(id);

        return "Product deleted successfully!";
    }
}