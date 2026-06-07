package com.example.serverforshop.services;

import com.example.serverforshop.domen.dto.ProductCreateDTO;
import com.example.serverforshop.domen.entities.Category;
import com.example.serverforshop.domen.entities.Order;
import com.example.serverforshop.domen.entities.Product;
import com.example.serverforshop.repository.CategoryRepository;
import com.example.serverforshop.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class ProductService {
    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public ResponseEntity<?> create(ProductCreateDTO product) {
        Category category = categoryRepository.findById(product.getCategory_id()).orElse(null);
        if (category == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Category not found"));
        } else {
            Product newProduct = new Product();
            newProduct.setName(product.getName());
            newProduct.setAmount(product.getAmount());
            newProduct.setPrice(product.getPrice());
            newProduct.setCategory(category);
            Product save = productRepository.save(newProduct);
            return ResponseEntity.ok(save);
        }

    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public ResponseEntity<?> getProduct(Long id) {
        Product product = productRepository.findById(id).orElse(null);
        if (product == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Product not found"));
        } else {
            return ResponseEntity.ok(product);
        }
    }

    public ResponseEntity<?> deleteProduct(Long id) {
        Product product = productRepository.findById(id).orElse(null);
        if (product == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Product not found"));
        } else {
            productRepository.deleteLinks(id);
            productRepository.deleteById(id);
            return ResponseEntity.ok(Map.of("response", "Product deleted successfully"));
        }
    }

    public ResponseEntity<?> putProduct(Long id, ProductCreateDTO product) {
        Product putProudct = productRepository.findById(id).orElse(null);
        Category category = categoryRepository.findById(product.getCategory_id()).orElse(null);

        if (putProudct == null || category == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Product or Category_id not found"));
        } else {
            putProudct.setName(product.getName());
            putProudct.setPrice(product.getPrice());
            putProudct.setAmount(product.getAmount());
            putProudct.setCategory(category);
            Product save = productRepository.save(putProudct);
            return ResponseEntity.ok(save);
        }


    }
}
