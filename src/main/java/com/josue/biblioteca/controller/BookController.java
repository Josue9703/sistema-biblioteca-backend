package com.josue.biblioteca.controller;

import com.josue.biblioteca.dto.book.BookCreateDTO;
import com.josue.biblioteca.dto.book.BookResponseDTO;
import com.josue.biblioteca.dto.book.BookUpdateDTO;
import com.josue.biblioteca.service.BookService;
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
@RequestMapping("/api/books")
@RequiredArgsConstructor
@Tag(name = "Libros", description = "Gestión de libros del sistema de biblioteca")
@SecurityRequirement(name = "bearerAuth")
public class BookController {

    private final BookService bookService;

    // =========================
    // GET ALL
    // =========================
    @Operation(
            summary = "Listar libros",
            description = "Obtiene todos los libros registrados en el sistema"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de libros obtenida correctamente"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<List<BookResponseDTO>> findAll() {

        return ResponseEntity.ok(bookService.findAll());
    }

    // =========================
    // GET BY ID
    // =========================
    @Operation(
            summary = "Buscar libro por ID",
            description = "Obtiene un libro específico por su ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Libro encontrado"),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<BookResponseDTO> findById(@PathVariable Long id) {

        return ResponseEntity.ok(bookService.findById(id));
    }

    // =========================
    // CREATE
    // =========================
    @Operation(
            summary = "Crear libro",
            description = "Permite registrar un nuevo libro"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Libro creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<BookResponseDTO> create(
            @Valid @RequestBody BookCreateDTO dto
    ) {

        return ResponseEntity.ok(bookService.save(dto));
    }

    // =========================
    // UPDATE
    // =========================
    @Operation(
            summary = "Actualizar libro",
            description = "Permite actualizar un libro existente"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Libro actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "Libro no encontrado"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<BookResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody BookUpdateDTO dto
    ) {

        return ResponseEntity.ok(bookService.update(id, dto));
    }
}