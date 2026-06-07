package com.example.serverforshop.services;

import com.example.serverforshop.domen.dto.CategoryCreateDTO;
import com.example.serverforshop.domen.entities.Category;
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
public class CategoryService {
    private CategoryRepository categoryRepository;
    private ProductRepository productRepository;

    public CategoryService(CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    public Category createCategory(CategoryCreateDTO category) {
        Category newCategory = new Category();
        newCategory.setCategory(category.getCategory());
        Category save = categoryRepository.save(newCategory);
        return categoryRepository.findById(save.getId()).orElse(new Category());
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public ResponseEntity<?> getCategory(Long id) {
        Category category = categoryRepository.findById(id).orElse(null);
        if (category == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Category not found"));
        } else {
            return ResponseEntity.ok(category);
        }
    }

    public ResponseEntity<?> deleteCategory(Long id) {
        Category category = categoryRepository.findById(id).orElse(null);
        if (category == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Category not found"));
        } else {
//            List<Product> listProduct = productRepository.findAllByCategory(category);
//            System.out.println(listProduct);
            productRepository.setCategoryByCategory(category);
            categoryRepository.deleteById(id);
            return ResponseEntity.ok(Map.of("response", "Category deleted successfully"));
        }
    }

    public ResponseEntity<?> putCategory(Long id, CategoryCreateDTO category) {
        Category putCategory = categoryRepository.findById(id).orElse(null);
        if (category == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Category not found"));
        } else {
            putCategory.setCategory(category.getCategory());
            Category save = categoryRepository.save(putCategory);
            return ResponseEntity.ok(save);
        }
    }
}
