package com.josue.biblioteca.controller;

import com.josue.biblioteca.dto.category.CategoryCreateDTO;
import com.josue.biblioteca.dto.category.CategoryResponseDTO;
import com.josue.biblioteca.dto.category.CategoryUpdateDTO;
import com.josue.biblioteca.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
@Tag(name = "Categorías", description = "Gestión de categorías de libros")
@SecurityRequirement(name = "bearerAuth")
public class CategoryController {

    private final CategoryService categoryService;

    // =========================
    // GET ALL
    // =========================
    @Operation(
            summary = "Listar categorías",
            description = "Obtiene todas las categorías registradas"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de categorías obtenida correctamente"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<List<CategoryResponseDTO>> findAll() {

        return ResponseEntity.ok(categoryService.findAll());
    }

    // =========================
    // GET BY ID
    // =========================
    @Operation(
            summary = "Buscar categoría por ID",
            description = "Obtiene una categoría específica por su ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Categoría encontrada"),
            @ApiResponse(responseCode = "404", description = "Categoría no encontrada"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<CategoryResponseDTO> findById(@PathVariable Integer id) {

        return ResponseEntity.ok(categoryService.findById(id));
    }

    // =========================
    // CREATE
    // =========================
    @Operation(
            summary = "Crear categoría",
            description = "Permite registrar una nueva categoría"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Categoría creada correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<CategoryResponseDTO> create(
            @Valid @RequestBody CategoryCreateDTO dto
    ) {

        return ResponseEntity.ok(categoryService.save(dto));
    }

    // =========================
    // UPDATE
    // =========================
    @Operation(
            summary = "Actualizar categoría",
            description = "Permite actualizar una categoría existente"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Categoría actualizada correctamente"),
            @ApiResponse(responseCode = "404", description = "Categoría no encontrada"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<CategoryResponseDTO> update(
            @PathVariable Integer id,
            @Valid @RequestBody CategoryUpdateDTO dto
    ) {

        return ResponseEntity.ok(categoryService.update(id, dto));
    }
}