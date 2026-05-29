package com.josue.biblioteca.dto.loan;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoanStatsDTO {

    private String mes;
    private Long total;

}