package com.josue.biblioteca.dto.loan;

import com.josue.biblioteca.dto.book.BookSimpleDTO;
import com.josue.biblioteca.dto.student.StudentSimpleDTO;
import com.josue.biblioteca.dto.fine.FineSimpleDTO;
import com.josue.biblioteca.enums.LoanStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class LoanResponseDTO {

    private Long id;
    private LocalDate loanDate;
    private LocalDate expectedReturnDate;
    private LocalDate actualReturnDate;
    private LoanStatus status;
    private StudentSimpleDTO student;
    private BookSimpleDTO book;
    private FineSimpleDTO fine;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}