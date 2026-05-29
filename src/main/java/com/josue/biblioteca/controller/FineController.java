package com.josue.biblioteca.controller;

import com.josue.biblioteca.dto.fine.FineResponseDTO;
import com.josue.biblioteca.service.FineService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

import java.util.List;

@RestController
@RequestMapping("/api/fines")
@RequiredArgsConstructor
@Tag(name = "Multas", description = "Gestión de multas por préstamos vencidos")
@SecurityRequirement(name = "bearerAuth")
public class FineController {

    private final FineService fineService;

    // =========================
    // 🔍 GET ALL FINES
    // =========================
    @Operation(
            summary = "Listar todas las multas",
            description = "Obtiene todas las multas registradas (ADMIN y LIBRARIAN)"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de multas obtenida correctamente"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<List<FineResponseDTO>> findAll() {

        return ResponseEntity.ok(fineService.findAll());
    }

    // =========================
    // 🔍 GET FINE BY ID
    // =========================
    @Operation(
            summary = "Buscar multa por ID",
            description = "Obtiene una multa específica por su ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Multa encontrada"),
            @ApiResponse(responseCode = "404", description = "Multa no encontrada"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<FineResponseDTO> findById(@PathVariable Long id) {

        return ResponseEntity.ok(fineService.findById(id));
    }

    // =========================
    // 💰 PAY FINE
    // =========================
    @Operation(
            summary = "Pagar multa",
            description = "Permite registrar el pago de una multa"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Multa pagada correctamente"),
            @ApiResponse(responseCode = "404", description = "Multa no encontrada"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @PutMapping("/{id}/pay")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<FineResponseDTO> payFine(@PathVariable Long id) {

        return ResponseEntity.ok(fineService.payFine(id));
    }

    // =========================
    // 🔍 GET MY FINES
    // =========================
    @Operation(
            summary = "Mis multas",
            description = "Obtiene las multas del estudiante autenticado"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de multas del estudiante"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @GetMapping("/my-fines")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<List<FineResponseDTO>> findMyFines(Authentication authentication) {

        return ResponseEntity.ok(fineService.findMyFines(authentication.getName()));
    }
}