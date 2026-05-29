package com.josue.biblioteca.mapper;

import com.josue.biblioteca.dto.user.*;
import com.josue.biblioteca.entity.Role;
import com.josue.biblioteca.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class UserMapper {

    private final RoleMapper roleMapper;

    // CREATE
    public User toEntity(UserCreateDTO dto, Role role) {
        if (dto == null) return null;

        User user = new User();

        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());

        // password se asigna pero NO se encripta aquí
        user.setPassword(dto.getPassword());

        user.setRole(role);

        // valor por defecto
        user.setEnabled(true);

        return user;
    }

    // UPDATE
    public void updateEntity(UserUpdateDTO dto, User user, Role role) {
        if (dto == null || user == null) return;

        // Email
        if (dto.getEmail() != null) {
            user.setEmail(dto.getEmail());
        }

        // Password (solo si viene)
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            user.setPassword(dto.getPassword());
        }

        // Enabled
        if (dto.getEnabled() != null) {
            user.setEnabled(dto.getEnabled());
        }

        // Role
        if (role != null) {
            user.setRole(role);
        }
    }

    // RESPONSE
    public UserResponseDTO toResponseDTO(User user) {
        if (user == null) return null;

        UserResponseDTO dto = new UserResponseDTO();

        // basic
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setEnabled(user.getEnabled());

        // relation (null safe)
        if (user.getRole() != null) {
            dto.setRole(roleMapper.toSimpleDTO(user.getRole()));
        }

        // audit
        dto.setCreatedAt(user.getCreatedAt());
        dto.setUpdatedAt(user.getUpdatedAt());

        return dto;
    }

    // SIMPLE
    public UserSimpleDTO toSimpleDTO(User user) {
        if (user == null) return null;

        UserSimpleDTO dto = new UserSimpleDTO();

        dto.setId(user.getId());
        dto.setUsername(user.getUsername());

        return dto;
    }

    // LIST
    public List<UserResponseDTO> toResponseDTOList(List<User> users) {
        if (users == null) return List.of();

        return users.stream()
                .map(this::toResponseDTO)
                .toList();
    }
}