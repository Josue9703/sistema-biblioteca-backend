package com.josue.biblioteca.service.impl;

import com.josue.biblioteca.dto.author.AuthorCreateDTO;
import com.josue.biblioteca.dto.author.AuthorResponseDTO;
import com.josue.biblioteca.dto.author.AuthorUpdateDTO;
import com.josue.biblioteca.entity.Author;
import com.josue.biblioteca.exception.BadRequestException;
import com.josue.biblioteca.exception.ResourceNotFoundException;
import com.josue.biblioteca.mapper.AuthorMapper;
import com.josue.biblioteca.repositories.AuthorRepository;
import com.josue.biblioteca.service.AuthorService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;

    public AuthorServiceImpl(AuthorRepository authorRepository, AuthorMapper authorMapper) {
        this.authorRepository = authorRepository;
        this.authorMapper = authorMapper;
    }

    // =========================
    // FIND ALL
    // =========================
    @Override
    @Transactional(readOnly = true)
    public List<AuthorResponseDTO> findAll() {
        List<Author> authors = authorRepository.findAll();
        return authorMapper.toResponseList(authors);
    }

    // =========================
    // FIND BY ID
    // =========================
    @Override
    @Transactional(readOnly = true)
    public AuthorResponseDTO findById(Integer id) {
        Author author = findAuthorOrThrow(id);
        return authorMapper.toResponseDTO(author);
    }

    // =========================
    // SAVE
    // =========================
    @Override
    public AuthorResponseDTO save(AuthorCreateDTO dto) {

        if (dto == null) {
            throw new BadRequestException("Author data cannot be null");
        }
        String name = normalizeName(dto.getName());

        if (authorRepository.findByNameIgnoreCase(name).isPresent()) {
            throw new BadRequestException("Author already exists with name: " + name);
        }
        Author author = authorMapper.toEntity(dto);
        author.setName(name);
        Author saved = authorRepository.save(author);
        return authorMapper.toResponseDTO(saved);
    }

    // =========================
    // UPDATE
    // =========================
    @Override
    public AuthorResponseDTO update(Integer id, AuthorUpdateDTO dto) {

        if (dto == null) {
            throw new BadRequestException("Author data cannot be null");
        }

        Author existing = findAuthorOrThrow(id);
        String name = normalizeName(dto.getName());

        authorRepository.findByNameIgnoreCase(name).ifPresent(foundAuthor -> {
            if (!foundAuthor.getId().equals(id)) {
                throw new BadRequestException("Author already exists with name: " + name);
            }
        });

        authorMapper.updateEntity(dto, existing);
        existing.setName(name);
        Author updated = authorRepository.save(existing);
        return authorMapper.toResponseDTO(updated);
    }

    // =========================
    // MÉTODOS PRIVADOS
    // =========================

    private Author findAuthorOrThrow(Integer id) {
        return authorRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
    }

    private String normalizeName(String name) {

        if (name == null || name.isBlank()) {
            throw new BadRequestException("Author name cannot be empty");
        }
        return name.trim().replaceAll("\\s+", " ");
    }
}