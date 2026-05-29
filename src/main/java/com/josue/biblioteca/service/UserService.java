package com.josue.biblioteca.service;

import com.josue.biblioteca.dto.user.*;

import java.util.List;

public interface UserService {

    List<UserResponseDTO> findAll();

    UserResponseDTO findById(Long id);

    UserResponseDTO findByUsername(String username);

    UserResponseDTO save(UserCreateDTO dto);

    UserResponseDTO update(Long id, UserUpdateDTO dto);

    UserResponseDTO assignRole(Long userId, String roleName);

    UserResponseDTO disableUser(Long id);

    UserResponseDTO enableUser(Long id);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}