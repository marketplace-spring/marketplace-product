package com.marketplace.product.manager;

import com.marketplace.product.dto.request.CategoryCreateRequestDTO;
import com.marketplace.product.dto.response.CategoryResponseDTO;
import com.marketplace.product.service.CategoryService;
import org.springframework.stereotype.Service;

@Service
public class CategoryManager {

    private final CategoryService categoryService;

    CategoryManager(CategoryService categoryService){
        this.categoryService = categoryService;
    }

    public CategoryResponseDTO create(CategoryCreateRequestDTO categoryCreateRequestDTO) {
        return categoryService.create(categoryCreateRequestDTO);
    }

    public CategoryResponseDTO getCategory(Integer id) {
        return categoryService.findOrException(id);
    }
}
