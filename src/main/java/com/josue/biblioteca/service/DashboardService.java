package com.josue.biblioteca.service;

import com.josue.biblioteca.dto.dashboard.*;
import com.josue.biblioteca.dto.dashboard.MostBorrowedBookDTO;
import java.util.List;

public interface DashboardService {

    DashboardStatsDTO getDashboardStats();

    List<MostBorrowedBookDTO> getMostBorrowedBooks();

    List<MostActiveStudentDTO> getMostActiveStudents();

    List<LoansPerMonthDTO> getLoansPerMonth();

}