package com.josue.biblioteca.dto.book;

import com.josue.biblioteca.dto.author.AuthorSimpleDTO;
import com.josue.biblioteca.dto.category.CategorySimpleDTO;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class BookResponseDTO {

    private Long id;
    private String title;
    private String isbn;
    private Integer stockTotal;
    private Integer stockAvailable;

    private AuthorSimpleDTO author;
    private CategorySimpleDTO category;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}