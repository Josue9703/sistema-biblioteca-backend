package com.josue.biblioteca.repositories;

import com.josue.biblioteca.entity.Fine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface FineRepository extends JpaRepository<Fine, Long> {

    List<Fine> findByPaidFalse();

    Optional<Fine> findByLoanId(Long loanId);

    boolean existsByLoanId(Long loanId);

    List<Fine> findByLoanStudentUserUsername(String username);

    @Query("""
    SELECT COUNT(f)
    FROM Fine f
    WHERE f.paid = false
    """)
    long countPendingFines();

    @Query("""
    SELECT COUNT(f)
    FROM Fine f
    WHERE f.paid = true
    """)
    long countPaidFines();

}