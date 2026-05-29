package com.josue.biblioteca.dto.student;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentUpdateDTO {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100)
    private String firstName;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(max = 100)
    private String lastName;

    @Email(message = "El correo debe tener un formato válido")
    @Size(max = 150)
    private String email;

    @Size(max = 20)
    private String phone;

    @NotNull(message = "Debe indicar si el estudiante está activo")
    private Boolean active;

}