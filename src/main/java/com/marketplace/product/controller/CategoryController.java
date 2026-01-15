package com.marketplace.product.controller;

import com.marketplace.product.dto.request.CategoryCreateRequestDTO;
import com.marketplace.product.dto.response.CategoryResponseDTO;
import com.marketplace.product.manager.CategoryManager;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {

    private final CategoryManager categoryManager;

    CategoryController(CategoryManager categoryManager) {
        this.categoryManager = categoryManager;
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> getCategory(@PathVariable Integer id) {
        return ResponseEntity.ok(categoryManager.getCategory(id));
    }

    @PostMapping
    public ResponseEntity<CategoryResponseDTO> create(@RequestBody @Valid CategoryCreateRequestDTO categoryCreateRequestDTO) {
        return ResponseEntity.ok(categoryManager.create(categoryCreateRequestDTO));
    }
}
