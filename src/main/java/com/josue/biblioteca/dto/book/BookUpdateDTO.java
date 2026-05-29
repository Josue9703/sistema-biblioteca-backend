package com.josue.biblioteca.dto.book;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookUpdateDTO {

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 200, message = "El título no puede superar los 200 caracteres")
    private String title;

    @NotBlank(message = "El ISBN es obligatorio")
    @Size(max = 20, message = "El ISBN no puede superar los 20 caracteres")
    @Pattern(regexp = "^[0-9-]+$", message = "El ISBN solo puede contener números y guiones")
    private String isbn;

    @NotNull(message = "El stock total es obligatorio")
    @Min(value = 1, message = "El stock total debe ser al menos 1")
    private Integer stockTotal;

    @NotNull(message = "Debe especificar el autor")
    private Integer authorId;

    @NotNull(message = "Debe especificar la categoría")
    private Integer categoryId;

}