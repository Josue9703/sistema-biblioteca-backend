package com.josue.biblioteca.service.impl;

import com.josue.biblioteca.dto.fine.FineResponseDTO;
import com.josue.biblioteca.entity.Fine;
import com.josue.biblioteca.entity.Loan;
import com.josue.biblioteca.exception.BadRequestException;
import com.josue.biblioteca.exception.ResourceNotFoundException;
import com.josue.biblioteca.mapper.FineMapper;
import com.josue.biblioteca.repositories.FineRepository;
import com.josue.biblioteca.service.FineService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class FineServiceImpl implements FineService {

    private final FineRepository fineRepository;
    private final FineMapper fineMapper;
    private static final BigDecimal FINE_PER_DAY = new BigDecimal("0.50");

    // =========================
    // FIND ALL
    // =========================
    @Override
    @Transactional(readOnly = true)
    public List<FineResponseDTO> findAll() {
        List<Fine> fines = fineRepository.findAll();
        return fineMapper.toResponseDTOList(fines);
    }

    // =========================
    // FIND BY ID
    // =========================
    @Override
    @Transactional(readOnly = true)
    public FineResponseDTO findById(Long id) {
        Fine fine = findFineOrThrow(id);
        return fineMapper.toResponseDTO(fine);
    }

    // =========================
    // PAY FINE
    // =========================
    @Override
    public FineResponseDTO payFine(Long id) {
        Fine fine = findFineOrThrow(id);

        if (fine.getPaid()) {
            throw new BadRequestException("Fine already paid");
        }

        fine.setPaid(true);
        Fine updated = fineRepository.save(fine);
        return fineMapper.toResponseDTO(updated);
    }

    // =========================
    // ⚠CREATE FINE
    // =========================
    @Override
    public FineResponseDTO createFine(Loan loan, int daysOverdue) {

        if (daysOverdue <= 0) {
            throw new BadRequestException("Days overdue must be greater than zero");
        }

        if (fineRepository.existsByLoanId(loan.getId())) {
            throw new BadRequestException("Fine already exists for this loan");
        }

        Fine fine = new Fine();
        fine.setLoan(loan);
        fine.setDaysOverdue(daysOverdue);
        BigDecimal amount = BigDecimal.valueOf(daysOverdue).multiply(FINE_PER_DAY);
        fine.setAmount(amount);
        fine.setPaid(false);
        Fine saved = fineRepository.save(fine);
        return fineMapper.toResponseDTO(saved);
    }

    // =========================
    // GET MY FINES
    // =========================
    @Override
    @Transactional(readOnly = true)
    public List<FineResponseDTO> findMyFines(String username) {
        List<Fine> fines = fineRepository.findByLoanStudentUserUsername(username);
        return fineMapper.toResponseDTOList(fines);
    }

    // =========================
    // MÉTODOS PRIVADOS
    // =========================

    private Fine findFineOrThrow(Long id) {
        return fineRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Fine not found with id: " + id));
    }
}