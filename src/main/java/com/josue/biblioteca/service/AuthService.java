package com.josue.biblioteca.service;

import com.josue.biblioteca.dto.auth.LoginRequestDTO;
import com.josue.biblioteca.dto.auth.LoginResponseDTO;
import com.josue.biblioteca.dto.auth.RegisterRequestDTO;

public interface AuthService {

    LoginResponseDTO login(LoginRequestDTO request);

    LoginResponseDTO register(RegisterRequestDTO request);

}