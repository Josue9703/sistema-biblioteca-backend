package com.josue.biblioteca.dto.fine;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FinePayDTO {

    @NotNull(message = "Debe indicar la multa")
    private Long fineId;

}