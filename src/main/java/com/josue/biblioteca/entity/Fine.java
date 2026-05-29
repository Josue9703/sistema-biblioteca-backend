package com.josue.biblioteca.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(
        name = "fines",
        indexes = {
                @Index(name = "idx_fines_paid", columnList = "paid"),
                @Index(name = "idx_fines_generated_date", columnList = "generated_date"),
                @Index(name = "idx_fines_loan", columnList = "loan_id")
        }
)

public class Fine extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Min(1)
    @Column(name = "days_overdue", nullable = false)
    private Integer daysOverdue;

    @NotNull
    @Positive
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private Boolean paid = false;

    @Column(name = "generated_date", nullable = false)
    private LocalDate generatedDate;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_id", nullable = false, unique = true)
    private Loan loan;

    @PrePersist
    public void prePersist() {
        if (this.generatedDate == null) {
            this.generatedDate = LocalDate.now();
        }
    }
}