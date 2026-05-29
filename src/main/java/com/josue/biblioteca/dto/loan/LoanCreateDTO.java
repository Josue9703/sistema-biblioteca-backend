package com.josue.biblioteca.dto.loan;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class LoanCreateDTO {

    @NotNull(message = "Debe especificar el estudiante")
    private Long studentId;

    @NotNull(message = "Debe especificar el libro")
    private Long bookId;

    @NotNull(message = "Debe indicar la fecha esperada de devolución")
    @Future(message = "La fecha de devolución debe ser futura")
    private LocalDate expectedReturnDate;

}