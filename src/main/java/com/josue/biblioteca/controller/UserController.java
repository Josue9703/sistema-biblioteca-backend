package com.josue.biblioteca.controller;

import com.josue.biblioteca.dto.user.*;
import com.josue.biblioteca.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "Usuarios", description = "Gestión de usuarios del sistema")
@SecurityRequirement(name = "bearerAuth")
public class UserController {

    private final UserService userService;

    // =========================
    // FIND ALL
    // =========================
    @Operation(
            summary = "Listar usuarios",
            description = "Obtiene todos los usuarios del sistema (Solo ADMIN)"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de usuarios"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserResponseDTO> findAll() {
        return userService.findAll();
    }

    // =========================
    // FIND BY ID
    // =========================
    @Operation(
            summary = "Buscar usuario por ID",
            description = "Obtiene un usuario por su ID"
    )
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponseDTO findById(@PathVariable Long id) {
        return userService.findById(id);
    }

    // =========================
    // FIND BY USERNAME
    // =========================
    @Operation(
            summary = "Buscar usuario por username",
            description = "Obtiene un usuario por su nombre de usuario"
    )
    @GetMapping("/username/{username}")
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponseDTO findByUsername(@PathVariable String username) {
        return userService.findByUsername(username);
    }

    // =========================
    // CHECK USERNAME
    // =========================
    @Operation(
            summary = "Verificar username",
            description = "Verifica si un username ya existe"
    )
    @GetMapping("/exists/username/{username}")
    @PreAuthorize("hasRole('ADMIN')")
    public boolean existsByUsername(@PathVariable String username) {
        return userService.existsByUsername(username);
    }

    // =========================
    // CHECK EMAIL
    // =========================
    @Operation(
            summary = "Verificar email",
            description = "Verifica si un email ya existe"
    )
    @GetMapping("/exists/email/{email}")
    @PreAuthorize("hasRole('ADMIN')")
    public boolean existsByEmail(@PathVariable String email) {
        return userService.existsByEmail(email);
    }

    // =========================
    // CREATE USER
    // =========================
    @Operation(
            summary = "Crear usuario",
            description = "Permite crear un nuevo usuario"
    )
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponseDTO save(@Valid @RequestBody UserCreateDTO dto) {
        return userService.save(dto);
    }

    // =========================
    // UPDATE USER
    // =========================
    @Operation(
            summary = "Actualizar usuario",
            description = "Permite actualizar un usuario existente"
    )
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponseDTO update(
            @PathVariable Long id,
            @Valid @RequestBody UserUpdateDTO dto
    ) {
        return userService.update(id, dto);
    }

    // =========================
    // ASSIGN ROLE
    // =========================
    @Operation(
            summary = "Asignar rol",
            description = "Permite asignar un rol a un usuario"
    )
    @PutMapping("/{id}/role")
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponseDTO assignRole(
            @PathVariable Long id,
            @RequestParam String roleName
    ) {
        return userService.assignRole(id, roleName);
    }

    // =========================
    // DISABLE USER
    // =========================
    @Operation(
            summary = "Deshabilitar usuario",
            description = "Permite deshabilitar un usuario"
    )
    @PutMapping("/{id}/disable")
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponseDTO disableUser(@PathVariable Long id) {
        return userService.disableUser(id);
    }

    // =========================
    // ENABLE USER
    // =========================
    @Operation(
            summary = "Habilitar usuario",
            description = "Permite habilitar un usuario"
    )
    @PutMapping("/{id}/enable")
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponseDTO enableUser(@PathVariable Long id) {
        return userService.enableUser(id);
    }
}