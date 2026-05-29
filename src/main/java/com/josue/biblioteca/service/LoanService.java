package com.josue.biblioteca.service;

import com.josue.biblioteca.dto.loan.LoanCreateDTO;
import com.josue.biblioteca.dto.loan.LoanResponseDTO;
import com.josue.biblioteca.dto.loan.LoanStatsDTO;
import com.josue.biblioteca.dto.loan.RecentLoanDTO;

import java.util.List;

public interface LoanService {

    List<LoanResponseDTO> findAll();

    LoanResponseDTO findById(Long id);

    LoanResponseDTO borrowBook(LoanCreateDTO dto);

    LoanResponseDTO returnBook(Long loanId);

    List<LoanResponseDTO> findLoansByStudent(Long studentId);

    List<LoanResponseDTO> findOverdueLoans();

    List<LoanResponseDTO> findLoansByUsername(String username);

    List<LoanResponseDTO> findLoansByStudent(String studentCode);

    List<LoanStatsDTO> getLoansPerMonth();

    List<LoanResponseDTO> getRecentLoans();

    List<RecentLoanDTO> getRecentLoansDashboard();

}