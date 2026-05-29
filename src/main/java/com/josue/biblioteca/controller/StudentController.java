package com.josue.biblioteca.controller;

import com.josue.biblioteca.dto.student.StudentCreateDTO;
import com.josue.biblioteca.dto.student.StudentResponseDTO;
import com.josue.biblioteca.dto.student.StudentUpdateDTO;
import com.josue.biblioteca.service.StudentService;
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
@RequestMapping("/api/students")
@RequiredArgsConstructor
@Tag(name = "Estudiantes", description = "Gestión de estudiantes del sistema")
@SecurityRequirement(name = "bearerAuth")
public class StudentController {

    private final StudentService studentService;

    // =========================
    // GET ALL
    // =========================
    @Operation(
            summary = "Listar estudiantes",
            description = "Obtiene todos los estudiantes registrados"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de estudiantes obtenida correctamente"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<List<StudentResponseDTO>> findAll() {

        return ResponseEntity.ok(studentService.findAll());
    }

    // =========================
    // GET BY ID
    // =========================
    @Operation(
            summary = "Buscar estudiante por ID",
            description = "Obtiene un estudiante específico por su ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Estudiante encontrado"),
            @ApiResponse(responseCode = "404", description = "Estudiante no encontrado"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<StudentResponseDTO> findById(@PathVariable Long id) {

        return ResponseEntity.ok(studentService.findById(id));
    }

    // =========================
    // CREATE
    // =========================
    @Operation(
            summary = "Crear estudiante",
            description = "Permite registrar un nuevo estudiante (Solo ADMIN)"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Estudiante creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<StudentResponseDTO> create(
            @Valid @RequestBody StudentCreateDTO dto
    ) {

        return ResponseEntity.ok(studentService.save(dto));
    }

    // =========================
    // UPDATE
    // =========================
    @Operation(
            summary = "Actualizar estudiante",
            description = "Permite actualizar un estudiante existente"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Estudiante actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "Estudiante no encontrado"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<StudentResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody StudentUpdateDTO dto
    ) {

        return ResponseEntity.ok(studentService.update(id, dto));
    }


    // =========================
    // EXISTS EMAIL
    // =========================
    @Operation(
            summary = "Verificar email",
            description = "Verifica si un correo electrónico ya existe"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Verificación realizada correctamente"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @GetMapping("/exists/email/{email}")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<Boolean> existsEmail(
            @PathVariable String email
    ) {
        return ResponseEntity.ok(studentService.existsByEmail(email)
        );
    }
}