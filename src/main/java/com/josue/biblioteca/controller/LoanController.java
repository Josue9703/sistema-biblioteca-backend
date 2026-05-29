package com.josue.biblioteca.controller;

import com.josue.biblioteca.dto.loan.LoanCreateDTO;
import com.josue.biblioteca.dto.loan.LoanResponseDTO;
import com.josue.biblioteca.dto.loan.LoanStatsDTO;
import com.josue.biblioteca.dto.loan.RecentLoanDTO;
import com.josue.biblioteca.service.LoanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
@Tag(name = "Préstamos", description = "Gestión de préstamos de libros")
@SecurityRequirement(name = "bearerAuth")
public class LoanController {

    private final LoanService loanService;

    // =========================
    // 🔍 GET ALL LOANS
    // =========================
    @Operation(
            summary = "Listar todos los préstamos",
            description = "Obtiene todos los préstamos registrados (ADMIN y LIBRARIAN)"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de préstamos obtenida correctamente"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public List<LoanResponseDTO> findAll() {
        return loanService.findAll();
    }

    // =========================
    // 🔍 GET MY LOANS
    // =========================
    @Operation(
            summary = "Mis préstamos",
            description = "Obtiene los préstamos del estudiante autenticado"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de préstamos del estudiante"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @GetMapping("/my-loans")
    @PreAuthorize("hasRole('STUDENT')")
    public List<LoanResponseDTO> findMyLoans(Authentication authentication) {
        return loanService.findLoansByUsername(authentication.getName());
    }

    // =========================
    // 📚 BORROW BOOK
    // =========================
    @Operation(
            summary = "Prestar libro",
            description = "Permite realizar el préstamo de un libro"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Préstamo realizado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @PostMapping("/borrow")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public LoanResponseDTO borrowBook(
            @Valid @RequestBody LoanCreateDTO dto
    ) {
        return loanService.borrowBook(dto);
    }

    // =========================
    // 🔄 RETURN BOOK
    // =========================
    @Operation(
            summary = "Devolver libro",
            description = "Permite registrar la devolución de un libro"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Libro devuelto correctamente"),
            @ApiResponse(responseCode = "404", description = "Préstamo no encontrado"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @PutMapping("/{id}/return")
    @PreAuthorize("hasAnyRole('LIBRARIAN','ADMIN')")
    public LoanResponseDTO returnBook(@PathVariable Long id) {
        return loanService.returnBook(id);
    }

    // =========================
    // ⏰ OVERDUE LOANS
    // =========================
    @Operation(
            summary = "Préstamos vencidos",
            description = "Obtiene la lista de préstamos vencidos"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de préstamos vencidos"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @GetMapping("/overdue")
    @PreAuthorize("hasAnyRole('LIBRARIAN','ADMIN')")
    public List<LoanResponseDTO> findOverdueLoans() {
        return loanService.findOverdueLoans();
    }

    // =========================
    // 🔍 GET LOANS BY STUDENT
    // =========================
    @Operation(
            summary = "Préstamos por estudiante",
            description = "Obtiene los préstamos de un estudiante específico"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de préstamos del estudiante"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @GetMapping("/student/{studentCode}")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public List<LoanResponseDTO> findLoansByStudent(@PathVariable String studentCode) {
        return loanService.findLoansByStudent(studentCode);
    }

    // =========================
    // 📊 LOANS PER MONTH (CHART)
    // =========================
    @Operation(
            summary = "Préstamos por mes",
            description = "Obtiene la cantidad de préstamos agrupados por mes"
    )
    @GetMapping("/stats/monthly")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public List<LoanStatsDTO> getLoansPerMonth() {
        return loanService.getLoansPerMonth();
    }

    // =========================
    // 🆕 RECENT LOANS (TABLA DASHBOARD)
    // =========================
    @Operation(
            summary = "Últimos préstamos",
            description = "Obtiene los últimos préstamos registrados"
    )
    @GetMapping("/recent")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public List<LoanResponseDTO> getRecentLoans() {
        return loanService.getRecentLoans();
    }

    // =========================
// 🆕 RECENT LOANS DASHBOARD
// =========================
    @Operation(
            summary = "Últimos préstamos (Dashboard)",
            description = "Obtiene los últimos préstamos con información simplificada para el dashboard"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de préstamos obtenida correctamente"),
            @ApiResponse(responseCode = "403", description = "No autorizado")
    })
    @GetMapping("/recent-dashboard")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public List<RecentLoanDTO> getRecentLoansDashboard() {
        return loanService.getRecentLoansDashboard();
    }

}