package com.josue.biblioteca.service;

import com.josue.biblioteca.dto.category.CategoryCreateDTO;
import com.josue.biblioteca.dto.category.CategoryResponseDTO;
import com.josue.biblioteca.dto.category.CategoryUpdateDTO;

import java.util.List;

public interface CategoryService {

    List<CategoryResponseDTO> findAll();

    CategoryResponseDTO findById(Integer id);

    CategoryResponseDTO save(CategoryCreateDTO dto);

    CategoryResponseDTO update(Integer id, CategoryUpdateDTO dto);

}