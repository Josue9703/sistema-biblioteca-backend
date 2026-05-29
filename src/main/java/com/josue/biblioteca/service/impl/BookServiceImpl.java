package com.josue.biblioteca.service.impl;

import com.josue.biblioteca.dto.book.BookCreateDTO;
import com.josue.biblioteca.dto.book.BookResponseDTO;
import com.josue.biblioteca.dto.book.BookUpdateDTO;
import com.josue.biblioteca.entity.Author;
import com.josue.biblioteca.entity.Book;
import com.josue.biblioteca.entity.Category;
import com.josue.biblioteca.exception.BadRequestException;
import com.josue.biblioteca.exception.ResourceNotFoundException;
import com.josue.biblioteca.mapper.BookMapper;
import com.josue.biblioteca.repositories.AuthorRepository;
import com.josue.biblioteca.repositories.BookRepository;
import com.josue.biblioteca.repositories.CategoryRepository;
import com.josue.biblioteca.service.BookService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final CategoryRepository categoryRepository;
    private final BookMapper bookMapper;

    public BookServiceImpl(
            BookRepository bookRepository,
            AuthorRepository authorRepository,
            CategoryRepository categoryRepository,
            BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.categoryRepository = categoryRepository;
        this.bookMapper = bookMapper;
    }

    // =========================
    // FIND ALL
    // =========================
    @Override
    @Transactional(readOnly = true)
    public List<BookResponseDTO> findAll() {

        List<Book> books = bookRepository.findAll();
        return bookMapper.toResponseList(books);
    }

    // =========================
    // FIND BY ID
    // =========================
    @Override
    @Transactional(readOnly = true)
    public BookResponseDTO findById(Long id) {
        Book book = findBookOrThrow(id);
        return bookMapper.toResponseDTO(book);
    }

    // =========================
    // SAVE
    // =========================
    @Override
    public BookResponseDTO save(BookCreateDTO dto) {

        if (dto == null) {
            throw new BadRequestException("Book data cannot be null");
        }
        Author author = findAuthorOrThrow(dto.getAuthorId());
        Category category = findCategoryOrThrow(dto.getCategoryId());
        Book book = bookMapper.toEntity(dto, author, category);
        normalizeBook(book);

        if (bookRepository.existsByIsbn(book.getIsbn())) {
            throw new BadRequestException("ISBN already exists");
        }

        validateStock(book);
        Book saved = bookRepository.save(book);
        return bookMapper.toResponseDTO(saved);
    }

    // =========================
    // UPDATE
    // =========================
    @Override
    public BookResponseDTO update(Long id, BookUpdateDTO dto) {

        if (dto == null) {
            throw new BadRequestException("Book data cannot be null");
        }
        Book existing = findBookOrThrow(id);
        String originalIsbn = existing.getIsbn();
        Author author = findAuthorOrThrow(dto.getAuthorId());
        Category category = findCategoryOrThrow(dto.getCategoryId());
        existing.setTitle(dto.getTitle());
        existing.setIsbn(dto.getIsbn());
        normalizeBook(existing);

        if (bookRepository.existsByIsbn(existing.getIsbn()) && !existing.getIsbn().equals(originalIsbn)) {
            throw new BadRequestException("ISBN already exists");
        }

        validateStockUpdate(dto, existing);
        bookMapper.updateEntity(dto, existing, author, category);

        if (existing.getStockAvailable() > existing.getStockTotal()) {
            existing.setStockAvailable(existing.getStockTotal());
        }

        normalizeBook(existing);
        Book updated = bookRepository.save(existing);
        return bookMapper.toResponseDTO(updated);
    }

    // =========================
    // MÉTODOS PRIVADOS
    // =========================

    private Book findBookOrThrow(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
    }

    private Author findAuthorOrThrow(Integer id) {
        return authorRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
    }

    private Category findCategoryOrThrow(Integer id) {
        return categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
    }

    private void validateStock(Book book) {

        if (book.getStockTotal() == null || book.getStockAvailable() == null) {
            throw new BadRequestException("Stock values cannot be null");
        }

        if (book.getStockTotal() < 0 || book.getStockAvailable() < 0) {
            throw new BadRequestException("Stock values cannot be negative");
        }

        if (book.getStockAvailable() > book.getStockTotal()) {
            throw new BadRequestException("Available stock cannot be greater than total stock");
        }
    }

    private void validateStockUpdate(BookUpdateDTO dto, Book existing) {

        if (dto.getStockTotal() == null) {
            throw new BadRequestException("Stock total cannot be null");
        }

        if (dto.getStockTotal() < 0) {
            throw new BadRequestException("Stock total cannot be negative");
        }

        if (existing.getStockAvailable() > dto.getStockTotal()) {
            throw new BadRequestException("New stock total cannot be less than available stock");
        }
    }

    private void normalizeBook(Book book) {

        if (book.getTitle() == null || book.getTitle().isBlank()) {
            throw new BadRequestException("Book title cannot be empty");
        }

        if (book.getIsbn() == null || book.getIsbn().isBlank()) {
            throw new BadRequestException("ISBN cannot be empty");
        }

        book.setTitle(book.getTitle().trim().replaceAll("\\s+", " "));
        book.setIsbn(book.getIsbn().trim());
    }
}