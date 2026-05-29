package com.josue.biblioteca.service.impl;

import com.josue.biblioteca.dto.dashboard.DashboardStatsDTO;
import com.josue.biblioteca.dto.dashboard.LoansPerMonthDTO;
import com.josue.biblioteca.dto.dashboard.MostActiveStudentDTO;
import com.josue.biblioteca.dto.dashboard.MostBorrowedBookDTO;
import com.josue.biblioteca.repositories.*;
import com.josue.biblioteca.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final BookRepository bookRepository;
    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final LoanRepository loanRepository;
    private final FineRepository fineRepository;


    // =========================
    // DASHBOARD STATS
    // =========================
    @Override
    public DashboardStatsDTO getDashboardStats() {

        DashboardStatsDTO stats = new DashboardStatsDTO();

        stats.setTotalBooks(bookRepository.count());
        stats.setTotalStudents(studentRepository.count());
        stats.setTotalUsers(userRepository.count());

        stats.setActiveLoans(loanRepository.countActiveLoans());
        stats.setOverdueLoans(loanRepository.countOverdueLoans());
        stats.setPendingFines(fineRepository.countPendingFines());

        return stats;
    }


    // =========================
    // MOST BORROWED BOOKS
    // =========================
    @Override
    public List<MostBorrowedBookDTO> getMostBorrowedBooks() {

        return loanRepository.findMostBorrowedBooks()
                .stream()
                .map(obj -> new MostBorrowedBookDTO(
                        (Long) obj[0],
                        (String) obj[1],
                        (String) obj[2],
                        (String) obj[3],
                        (String) obj[4],
                        (Long) obj[5]
                ))
                .toList();
    }


    // =========================
    // MOST ACTIVE STUDENTS
    // =========================
    @Override
    public List<MostActiveStudentDTO> getMostActiveStudents() {

        return loanRepository.findStudentsWithMostLoans()
                .stream()
                .map(obj -> new MostActiveStudentDTO(
                        (Long) obj[0],
                        (String) obj[1],
                        (String) obj[2],
                        (String) obj[3],
                        (Long) obj[4]
                ))
                .toList();
    }


    // =========================
    // LOANS PER MONTH
    // =========================
    @Override
    public List<LoansPerMonthDTO> getLoansPerMonth() {

        return loanRepository.findLoansPerMonth()
                .stream()
                .map(obj -> new LoansPerMonthDTO(
                        (Integer) obj[0],
                        (Integer) obj[1],
                        (Long) obj[2]
                ))
                .toList();
    }

}