package com.josue.biblioteca.mapper;

import com.josue.biblioteca.dto.book.*;
import com.josue.biblioteca.entity.Book;
import com.josue.biblioteca.entity.Author;
import com.josue.biblioteca.entity.Category;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class BookMapper {

    private final AuthorMapper authorMapper;
    private final CategoryMapper categoryMapper;

    // CREATE
    public Book toEntity(BookCreateDTO dto, Author author, Category category) {
        if (dto == null) return null;

        Book book = new Book();

        // basic
        book.setTitle(dto.getTitle());
        book.setIsbn(dto.getIsbn());
        book.setStockTotal(dto.getStockTotal());

        // business logic inicial
        book.setStockAvailable(dto.getStockTotal());

        // relations
        book.setAuthor(author);
        book.setCategory(category);

        return book;
    }

    // UPDATE
    public void updateEntity(BookUpdateDTO dto, Book book, Author author, Category category) {
        if (dto == null || book == null) return;

        // basic
        if (dto.getTitle() != null) {
            book.setTitle(dto.getTitle());
        }

        if (dto.getIsbn() != null) {
            book.setIsbn(dto.getIsbn());
        }

        // manejo profesional de stock
        if (dto.getStockTotal() != null) {
            int difference = dto.getStockTotal() - book.getStockTotal();
            book.setStockTotal(dto.getStockTotal());
            book.setStockAvailable(book.getStockAvailable() + difference);
        }

        // relations
        if (author != null) {
            book.setAuthor(author);
        }

        if (category != null) {
            book.setCategory(category);
        }
    }

    // RESPONSE
    public BookResponseDTO toResponseDTO(Book book) {
        if (book == null) return null;

        BookResponseDTO dto = new BookResponseDTO();

        // basic
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setIsbn(book.getIsbn());
        dto.setStockTotal(book.getStockTotal());
        dto.setStockAvailable(book.getStockAvailable());

        // relations (con null safety)
        if (book.getAuthor() != null) {
            dto.setAuthor(authorMapper.toSimpleDTO(book.getAuthor()));
        }

        if (book.getCategory() != null) {
            dto.setCategory(categoryMapper.toSimpleDTO(book.getCategory()));
        }

        // audit
        dto.setCreatedAt(book.getCreatedAt());
        dto.setUpdatedAt(book.getUpdatedAt());

        return dto;
    }

    // SIMPLE
    public BookSimpleDTO toSimpleDTO(Book book) {
        if (book == null) return null;

        BookSimpleDTO dto = new BookSimpleDTO();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setIsbn(book.getIsbn());
        return dto;
    }

    // LIST
    public List<BookResponseDTO> toResponseList(List<Book> books) {
        return books.stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public List<BookSimpleDTO> toSimpleList(List<Book> books) {
        return books.stream()
                .map(this::toSimpleDTO)
                .toList();
    }
}