package com.josue.biblioteca.dto.user;

import com.josue.biblioteca.dto.role.RoleSimpleDTO;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class UserResponseDTO {

    private Long id;
    private String username;
    private String email;
    private Boolean enabled;

    private RoleSimpleDTO role;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}