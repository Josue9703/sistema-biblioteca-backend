package com.josue.biblioteca.controller;

import com.josue.biblioteca.dto.author.AuthorCreateDTO;
import com.josue.biblioteca.dto.author.AuthorResponseDTO;
import com.josue.biblioteca.dto.author.AuthorUpdateDTO;
import com.josue.biblioteca.service.AuthorService;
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
@RequestMapping("/api/authors")
@RequiredArgsConstructor
@Tag(name = "Autores", description = "Gestión de autores del sistema")
@SecurityRequirement(name = "bearerAuth")
public class AuthorController {

    private final AuthorService authorService;

    // =========================
    // FIND ALL
    // =========================
    @Operation(
            summary = "Listar autores",
            description = "Obtiene la lista de todos los autores registrados"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de autores obtenida correctamente"),
            @ApiResponse(responseCode = "403", description = "No tiene permisos para acceder")
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public List<AuthorResponseDTO> findAll() {
        return authorService.findAll();
    }

    // =========================
    // FIND BY ID
    // =========================
    @Operation(
            summary = "Buscar autor por ID",
            description = "Obtiene un autor específico por su ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Autor encontrado"),
            @ApiResponse(responseCode = "404", description = "Autor no encontrado"),
            @ApiResponse(responseCode = "403", description = "No tiene permisos")
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public AuthorResponseDTO findById(@PathVariable Integer id) {
        return authorService.findById(id);
    }

    // =========================
    // CREATE
    // =========================
    @Operation(
            summary = "Crear autor",
            description = "Permite registrar un nuevo autor"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Autor creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "403", description = "No tiene permisos")
    })
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public AuthorResponseDTO save(
            @Valid @RequestBody AuthorCreateDTO dto
    ) {
        return authorService.save(dto);
    }

    // =========================
    // UPDATE
    // =========================
    @Operation(
            summary = "Actualizar autor",
            description = "Permite actualizar la información de un autor"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Autor actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "Autor no encontrado"),
            @ApiResponse(responseCode = "403", description = "No tiene permisos")
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public AuthorResponseDTO update(
            @PathVariable Integer id,
            @Valid @RequestBody AuthorUpdateDTO dto
    ) {
        return authorService.update(id, dto);
    }
}