package com.josue.biblioteca.dto.dashboard;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MostBorrowedBookDTO {

    private Long bookId;
    private String title;
    private String isbn;
    private String author;
    private String category;
    private Long totalLoans;

}