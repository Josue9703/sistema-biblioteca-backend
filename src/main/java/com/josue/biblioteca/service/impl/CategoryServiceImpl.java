package com.josue.biblioteca.service.impl;

import com.josue.biblioteca.dto.category.CategoryCreateDTO;
import com.josue.biblioteca.dto.category.CategoryResponseDTO;
import com.josue.biblioteca.dto.category.CategoryUpdateDTO;
import com.josue.biblioteca.entity.Category;
import com.josue.biblioteca.exception.BadRequestException;
import com.josue.biblioteca.exception.ResourceNotFoundException;
import com.josue.biblioteca.mapper.CategoryMapper;
import com.josue.biblioteca.repositories.CategoryRepository;
import com.josue.biblioteca.service.CategoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryServiceImpl(CategoryRepository categoryRepository, CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    // =========================
    // FIND ALL
    // =========================
    @Override
    @Transactional(readOnly = true)
    public List<CategoryResponseDTO> findAll() {
        List<Category> categories = categoryRepository.findAll();
        return categoryMapper.toResponseList(categories);
    }

    // =========================
    // FIND BY ID
    // =========================
    @Override
    @Transactional(readOnly = true)
    public CategoryResponseDTO findById(Integer id) {
        Category category = findCategoryOrThrow(id);
        return categoryMapper.toResponseDTO(category);
    }

    // =========================
    // SAVE
    // =========================
    @Override
    public CategoryResponseDTO save(CategoryCreateDTO dto) {

        if (dto == null) {
            throw new BadRequestException("Category data cannot be null");
        }
        String name = normalizeName(dto.getName());

        if (categoryRepository.existsByNameIgnoreCase(name)) {
            throw new BadRequestException("Category already exists with name: " + name);
        }

        Category category = categoryMapper.toEntity(dto);
        category.setName(name);
        Category saved = categoryRepository.save(category);
        return categoryMapper.toResponseDTO(saved);
    }

    // =========================
    // UPDATE
    // =========================
    @Override
    public CategoryResponseDTO update(Integer id, CategoryUpdateDTO dto) {

        if (dto == null) {
            throw new BadRequestException("Category data cannot be null");
        }

        Category existing = findCategoryOrThrow(id);
        String name = normalizeName(dto.getName());
        categoryRepository.findByNameIgnoreCase(name).ifPresent(foundCategory -> {
            if (!foundCategory.getId().equals(id)) {
                throw new BadRequestException("Category already exists with name: " + name);
            }
        });

        categoryMapper.updateEntity(dto, existing);
        existing.setName(name);
        Category updated = categoryRepository.save(existing);
        return categoryMapper.toResponseDTO(updated);
    }

    // =========================
    // MÉTODOS PRIVADOS
    // =========================

    private Category findCategoryOrThrow(Integer id) {
        return categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
    }

    private String normalizeName(String name) {
        if (name == null || name.isBlank()) {
            throw new BadRequestException("Category name cannot be empty");
        }
        return name.trim().replaceAll("\\s+", " ");
    }
}