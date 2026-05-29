package com.josue.biblioteca.dto.user;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserCreateDTO {

    @NotBlank(message = "El username es obligatorio")
    @Size(max = 50)
    private String username;

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
    private String password;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Debe tener formato de correo válido")
    @Size(max = 150)
    private String email;

    @NotNull(message = "Debe especificar el rol")
    private Long roleId;

}