package com.josue.biblioteca.dto.loan;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class RecentLoanDTO {

    private String bookTitle;
    private String studentName;
    private LocalDate loanDate;
    private String status;
}