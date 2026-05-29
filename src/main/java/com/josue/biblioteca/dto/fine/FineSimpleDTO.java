package com.josue.biblioteca.dto.fine;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class FineSimpleDTO {

    private Long id;
    private BigDecimal amount;
    private Boolean paid;

}