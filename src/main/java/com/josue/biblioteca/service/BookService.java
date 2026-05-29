package com.josue.biblioteca.service;

import com.josue.biblioteca.dto.book.BookCreateDTO;
import com.josue.biblioteca.dto.book.BookResponseDTO;
import com.josue.biblioteca.dto.book.BookUpdateDTO;

import java.util.List;

public interface BookService {

    List<BookResponseDTO> findAll();

    BookResponseDTO findById(Long id);

    BookResponseDTO save(BookCreateDTO dto);

    BookResponseDTO update(Long id, BookUpdateDTO dto);

}