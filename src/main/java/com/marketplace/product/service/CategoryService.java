package com.marketplace.product.service;

import com.marketplace.product.dto.request.CategoryCreateRequestDTO;
import com.marketplace.product.dto.response.CategoryResponseDTO;
import com.marketplace.product.entity.Category;
import com.marketplace.product.mapper.CategoryMapper;
import com.marketplace.product.repository.CategoryRepository;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryService(
            CategoryRepository categoryRepository,
            CategoryMapper categoryMapper
    ) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    public CategoryResponseDTO create(CategoryCreateRequestDTO categoryCreateRequestDTO) {
        Category category = categoryMapper.convert(categoryCreateRequestDTO);
        if (categoryCreateRequestDTO.getParentId() !=null) {
            var parent = categoryRepository.findById(categoryCreateRequestDTO.getParentId())
                    .orElseThrow(() -> new IllegalArgumentException("Parent category with name " + categoryCreateRequestDTO.getParentId() + " does not exist"));
            category.setParent(parent);
        }

        if (categoryRepository.existsByName(categoryCreateRequestDTO.getName())) {
            throw new IllegalArgumentException("Category with name " + categoryCreateRequestDTO.getName() + " already exists");
        }

        category = categoryRepository.save(category);
        return categoryMapper.convert(category);
    }

    public CategoryResponseDTO findOrException(Integer id) {
        return categoryRepository.findById(id)
                .map(categoryMapper::convert)
                .orElseThrow(() -> new IllegalArgumentException("Category with name " + id + " does not exist"));
    }
}
