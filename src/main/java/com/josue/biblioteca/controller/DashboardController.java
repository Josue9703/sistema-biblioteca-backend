package com.josue.biblioteca.controller;

import com.josue.biblioteca.dto.dashboard.DashboardStatsDTO;
import com.josue.biblioteca.dto.dashboard.LoansPerMonthDTO;
import com.josue.biblioteca.dto.dashboard.MostActiveStudentDTO;
import com.josue.biblioteca.dto.dashboard.MostBorrowedBookDTO;
import com.josue.biblioteca.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@Tag(name = "Dashboard", description = "Dashboard administrativo del sistema")
@SecurityRequirement(name = "bearerAuth")
public class DashboardController {

    private final DashboardService dashboardService;

    // =========================
    // DASHBOARD STATS
    // =========================
    @Operation(
            summary = "Obtener estadísticas del dashboard",
            description = "Obtiene las estadísticas principales del sistema para el dashboard del administrador"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Estadísticas obtenidas correctamente"),
            @ApiResponse(responseCode = "403", description = "No tiene permisos para acceder")
    })
    @GetMapping("/stats")
    @PreAuthorize("hasRole('ADMIN')")
    public DashboardStatsDTO getDashboardStats(){
        return dashboardService.getDashboardStats();
    }


    // =========================
    // MOST BORROWED BOOKS
    // =========================
    @Operation(
            summary = "Libros más prestados",
            description = "Obtiene los libros más prestados del sistema"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Datos obtenidos correctamente"),
            @ApiResponse(responseCode = "403", description = "No tiene permisos")
    })
    @GetMapping("/most-borrowed-books")
    @PreAuthorize("hasRole('ADMIN')")
    public List<MostBorrowedBookDTO> getMostBorrowedBooks() {
        return dashboardService.getMostBorrowedBooks();
    }


    // =========================
    // MOST ACTIVE STUDENTS
    // =========================
    @Operation(
            summary = "Estudiantes más activos",
            description = "Obtiene los estudiantes con más préstamos"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Datos obtenidos correctamente"),
            @ApiResponse(responseCode = "403", description = "No tiene permisos")
    })
    @GetMapping("/most-active-students")
    @PreAuthorize("hasRole('ADMIN')")
    public List<MostActiveStudentDTO> getMostActiveStudents() {
        return dashboardService.getMostActiveStudents();
    }


    // =========================
    // LOANS PER MONTH
    // =========================
    @Operation(
            summary = "Préstamos por mes",
            description = "Obtiene la cantidad de préstamos agrupados por mes"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Datos obtenidos correctamente"),
            @ApiResponse(responseCode = "403", description = "No tiene permisos")
    })
    @GetMapping("/loans-per-month")
    @PreAuthorize("hasRole('ADMIN')")
    public List<LoansPerMonthDTO> getLoansPerMonth() {
        return dashboardService.getLoansPerMonth();
    }

}