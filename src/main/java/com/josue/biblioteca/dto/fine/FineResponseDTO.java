package com.josue.biblioteca.dto.fine;

import com.josue.biblioteca.dto.loan.LoanSimpleDTO;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class FineResponseDTO {

    private Long id;
    private Integer daysOverdue;
    private BigDecimal amount;
    private Boolean paid;
    private LocalDate generatedDate;
    private LoanSimpleDTO loan;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}