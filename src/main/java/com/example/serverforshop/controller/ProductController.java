package com.example.serverforshop.controller;

import com.example.serverforshop.domen.dto.ProductCreateDTO;
import com.example.serverforshop.domen.entities.Product;
import com.example.serverforshop.services.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("products/create")
    public ResponseEntity<?> create(@RequestBody ProductCreateDTO product) {
        return productService.create(product);
    }

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/products/get/{id}")
    public ResponseEntity<?> getProduct(@PathVariable Long id) {
        return productService.getProduct(id);
    }

    @DeleteMapping("/products/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        return productService.deleteProduct(id);
    }

    @PutMapping("/products/put/{id}")
    public ResponseEntity<?> putProduct(@PathVariable Long id, @RequestBody ProductCreateDTO product) {
        return productService.putProduct(id, product);
    }

}
