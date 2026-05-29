package com.josue.biblioteca.repositories;

import com.josue.biblioteca.entity.Loan;
import com.josue.biblioteca.entity.Student;
import com.josue.biblioteca.enums.LoanStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    List<Loan> findByStudentId(Long studentId);

    List<Loan> findByBookId(Long bookId);

    List<Loan> findByStatus(LoanStatus status);

    List<Loan> findByStudentIdAndStatus(Long studentId, LoanStatus status);

    boolean existsByBookIdAndStatus(Long bookId, LoanStatus status);

    long countByStudentIdAndStatus(Long studentId, LoanStatus status);

    List<Loan> findTop5ByOrderByLoanDateDesc();

    @Query("""
    SELECT 
        b.id,
        b.title,
        b.isbn,
        a.name,
        c.name,
        COUNT(l)
    FROM Loan l
    JOIN l.book b
    JOIN b.author a
    JOIN b.category c
    GROUP BY 
        b.id,
        b.title,
        b.isbn,
        a.name,
        c.name
    ORDER BY COUNT(l) DESC
    """)
    List<Object[]> findMostBorrowedBooks();

    @Query("""
    SELECT s.id, s.studentCode, s.firstName, s.lastName, COUNT(l)
    FROM Loan l
    JOIN l.student s
    GROUP BY s.id, s.studentCode, s.firstName, s.lastName
    ORDER BY COUNT(l) DESC
    """)
    List<Object[]> findStudentsWithMostLoans();

    List<Loan> findByStatusAndExpectedReturnDateBefore(
            LoanStatus status,
            LocalDate date
    );

    List<Loan> findByStudent(Student student);

    @Query("""
    SELECT COUNT(l)
    FROM Loan l
    WHERE l.status = 'BORROWED'
    """)
    long countActiveLoans();

    @Query("""
    SELECT COUNT(l)
    FROM Loan l
    WHERE l.actualReturnDate IS NULL
    AND l.expectedReturnDate < CURRENT_DATE
    """)
    long countOverdueLoans();

    @Query("""
    SELECT 
        YEAR(l.loanDate),
        MONTH(l.loanDate),
        COUNT(l)
    FROM Loan l
    GROUP BY 
        YEAR(l.loanDate),
        MONTH(l.loanDate)
    ORDER BY 
        YEAR(l.loanDate),
        MONTH(l.loanDate)
    """)
    List<Object[]> findLoansPerMonth();

    @Query("""
    SELECT 
        b.title,
        CONCAT(s.firstName, ' ', s.lastName),
        l.loanDate,
        l.status
    FROM Loan l
    JOIN l.book b
    JOIN l.student s
    ORDER BY l.loanDate DESC
    """)
    List<Object[]> findRecentLoans();
}