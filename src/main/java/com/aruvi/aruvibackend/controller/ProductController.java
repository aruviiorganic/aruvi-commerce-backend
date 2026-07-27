package com.aruvi.aruvibackend.controller;

import com.aruvi.aruvibackend.dto.ProductResponse;
import com.aruvi.aruvibackend.entity.Product;
import com.aruvi.aruvibackend.service.ProductService;
import jakarta.annotation.PostConstruct;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.aruvi.aruvibackend.dto.ProductRequest;
import com.aruvi.aruvibackend.dto.ProductResponse;
import jakarta.validation.Valid;
import com.aruvi.aruvibackend.service.FileStorageService;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import org.springframework.data.domain.Page;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @PostConstruct
    public void init() {
        System.out.println(">>> ProductController Loaded <<<");
    }

    private final ProductService productService;
    private final FileStorageService fileStorageService;

    public ProductController(ProductService productService,
                             FileStorageService fileStorageService) {

        this.productService = productService;
        this.fileStorageService = fileStorageService;
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @PostMapping
    public ProductResponse saveProduct(@Valid @RequestBody ProductRequest request) {
        System.out.println("Request = " + request);
        System.out.println("MRP = " + request.getMrp());
        System.out.println("Selling Price = " + request.getSellingPrice());
        System.out.println("Stock = " + request.getStock());
        System.out.println("Weight = " + request.getWeight());
        return productService.saveProduct(request);
    }

    @GetMapping
    public Page<Product> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        return productService.getAllProducts(page, size, sortBy, direction);
    }

    @GetMapping("/search")
    public List<Product> searchProducts(@RequestParam String name) {
        return productService.searchProducts(name);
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
    @PostMapping("/upload")
    public String uploadImage(@RequestParam("file") MultipartFile file)
            throws IOException {

        return fileStorageService.saveFile(file);
    }

    @GetMapping("/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category) {
        return productService.getProductsByCategory(category);
    }

}