package com.josue.biblioteca.mapper;

import com.josue.biblioteca.dto.category.*;
import com.josue.biblioteca.entity.Category;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CategoryMapper {

    // CREATE
    public Category toEntity(CategoryCreateDTO dto) {
        if (dto == null) return null;

        Category category = new Category();
        category.setName(dto.getName());
        return category;
    }

    // UPDATE
    public void updateEntity(CategoryUpdateDTO dto, Category category) {
        if (dto == null || category == null) return;

        category.setName(dto.getName());
    }

    // RESPONSE
    public CategoryResponseDTO toResponseDTO(Category category) {
        if (category == null) return null;

        CategoryResponseDTO dto = new CategoryResponseDTO();

        // basic
        dto.setId(category.getId());
        dto.setName(category.getName());

        // audit
        dto.setCreatedAt(category.getCreatedAt());
        dto.setUpdatedAt(category.getUpdatedAt());

        return dto;
    }

    // SIMPLE
    public CategorySimpleDTO toSimpleDTO(Category category) {
        if (category == null) return null;

        CategorySimpleDTO dto = new CategorySimpleDTO();
        dto.setId(category.getId());
        dto.setName(category.getName());
        return dto;
    }

    // LIST
    public List<CategoryResponseDTO> toResponseList(List<Category> categories) {
        return categories.stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public List<CategorySimpleDTO> toSimpleList(List<Category> categories) {
        return categories.stream()
                .map(this::toSimpleDTO)
                .toList();
    }
}