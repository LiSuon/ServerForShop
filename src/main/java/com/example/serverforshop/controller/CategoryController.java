package com.example.serverforshop.controller;

import com.example.serverforshop.domen.dto.CategoryCreateDTO;
import com.example.serverforshop.domen.entities.Category;
import com.example.serverforshop.services.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CategoryController {
    private CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping(value = "/categories/create")
    public Category createCategory(@RequestBody CategoryCreateDTO category) {
        return categoryService.createCategory(category);
    }

    @GetMapping("/categories")
    public List<Category> getAllCategories() {
        return categoryService.getAllCategories();
    }

    @GetMapping("/categories/get/{id}")
    public ResponseEntity<?> getCategory(@PathVariable Long id) {
        return categoryService.getCategory(id);
    }

    @DeleteMapping("/categories/delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long id) {
        return categoryService.deleteCategory(id);
    }

    @PutMapping("/categories/put/{id}")
    public ResponseEntity<?> putCategory(@PathVariable Long id, @RequestBody CategoryCreateDTO category) {
        return categoryService.putCategory(id, category);
    }
}
