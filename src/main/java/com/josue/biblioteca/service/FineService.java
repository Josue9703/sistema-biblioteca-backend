package com.josue.biblioteca.service;

import com.josue.biblioteca.dto.fine.FineResponseDTO;
import com.josue.biblioteca.entity.Loan;

import java.util.List;

public interface FineService {

    List<FineResponseDTO> findAll();

    FineResponseDTO findById(Long id);

    FineResponseDTO payFine(Long id);

    FineResponseDTO createFine(Loan loan, int daysOverdue);

    List<FineResponseDTO> findMyFines(String username);
}