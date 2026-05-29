package com.josue.biblioteca.entity;

import com.josue.biblioteca.enums.LoanStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.PastOrPresent;

@Getter
@Setter
@Entity
@Table(
        name = "loans",
        indexes = {
                @Index(name = "idx_loans_student", columnList = "student_id"),
                @Index(name = "idx_loans_book", columnList = "book_id"),
                @Index(name = "idx_loans_status", columnList = "status"),
                @Index(name = "idx_loans_loan_date", columnList = "loan_date")
        }
)
public class Loan extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @PastOrPresent
    @Column(name = "loan_date", nullable = false)
    private LocalDate loanDate;

    @NotNull
    @Future
    @Column(name = "expected_return_date", nullable = false)
    private LocalDate expectedReturnDate;

    @Column(name = "actual_return_date")
    private LocalDate actualReturnDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanStatus status;

    @NotNull(message = "El estudiante es obligatorio")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @NotNull(message = "El libro es obligatorio")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @OneToOne(mappedBy = "loan", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Fine fine;

    @PrePersist
    public void prePersist() {
        if (this.loanDate == null) {
            this.loanDate = LocalDate.now();
        }
        if (this.status == null) {
            this.status = LoanStatus.BORROWED;
        }
    }

    public boolean isOverdue() {
        return actualReturnDate == null &&
                expectedReturnDate.isBefore(LocalDate.now());
    }

    public boolean isActive() {
        return status == LoanStatus.BORROWED;
    }
}