package com.josue.biblioteca.dto.dashboard;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoansPerMonthDTO {

    private Integer year;
    private Integer month;
    private Long totalLoans;

}