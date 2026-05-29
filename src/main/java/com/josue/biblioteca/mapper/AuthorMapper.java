package com.josue.biblioteca.mapper;

import com.josue.biblioteca.dto.author.*;
import com.josue.biblioteca.entity.Author;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AuthorMapper {

    // CREATE
    public Author toEntity(AuthorCreateDTO dto) {
        if (dto == null) return null;

        Author author = new Author();
        author.setName(dto.getName());
        return author;
    }

    // UPDATE
    public void updateEntity(AuthorUpdateDTO dto, Author author) {
        if (dto == null || author == null) return;

        author.setName(dto.getName());
    }

    // RESPONSE
    public AuthorResponseDTO toResponseDTO(Author author) {
        if (author == null) return null;

        AuthorResponseDTO dto = new AuthorResponseDTO();

        // basic
        dto.setId(author.getId());
        dto.setName(author.getName());

        // audit
        dto.setCreatedAt(author.getCreatedAt());
        dto.setUpdatedAt(author.getUpdatedAt());

        return dto;
    }

    // SIMPLE
    public AuthorSimpleDTO toSimpleDTO(Author author) {
        if (author == null) return null;

        AuthorSimpleDTO dto = new AuthorSimpleDTO();
        dto.setId(author.getId());
        dto.setName(author.getName());
        return dto;
    }

    // LIST
    public List<AuthorResponseDTO> toResponseList(List<Author> authors) {
        if (authors == null) return null;

        return authors.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public List<AuthorSimpleDTO> toSimpleList(List<Author> authors) {
        if (authors == null) return null;

        return authors.stream()
                .map(this::toSimpleDTO)
                .collect(Collectors.toList());
    }
}