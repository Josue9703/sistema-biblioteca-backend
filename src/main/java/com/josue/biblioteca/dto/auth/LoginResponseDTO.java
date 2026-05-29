package com.josue.biblioteca.dto.auth;

import com.josue.biblioteca.dto.user.UserResponseDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponseDTO {

    private String token;
    private UserResponseDTO user;

}