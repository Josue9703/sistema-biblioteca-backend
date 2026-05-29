package com.josue.biblioteca.mapper;

import com.josue.biblioteca.dto.loan.*;
import com.josue.biblioteca.entity.Book;
import com.josue.biblioteca.entity.Loan;
import com.josue.biblioteca.entity.Student;
import com.josue.biblioteca.enums.LoanStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class LoanMapper {

    private final StudentMapper studentMapper;
    private final BookMapper bookMapper;
    private final FineMapper fineMapper;

    // CREATE
    public Loan toEntity(LoanCreateDTO dto, Student student, Book book) {
        if (dto == null) return null;

        Loan loan = new Loan();

        // relations
        loan.setStudent(student);
        loan.setBook(book);

        // valores iniciales (lógica ligera permitida)
        loan.setLoanDate(LocalDate.now());
        loan.setExpectedReturnDate(dto.getExpectedReturnDate());
        loan.setStatus(LoanStatus.BORROWED);

        return loan;
    }

    // RESPONSE
    public LoanResponseDTO toResponseDTO(Loan loan) {
        if (loan == null) return null;

        LoanResponseDTO dto = new LoanResponseDTO();

        // basic
        dto.setId(loan.getId());
        dto.setLoanDate(loan.getLoanDate());
        dto.setExpectedReturnDate(loan.getExpectedReturnDate());
        dto.setActualReturnDate(loan.getActualReturnDate());
        dto.setStatus(loan.getStatus());

        // relaciones (null safe)
        if (loan.getStudent() != null) {
            dto.setStudent(studentMapper.toSimpleDTO(loan.getStudent()));
        }

        if (loan.getBook() != null) {
            dto.setBook(bookMapper.toSimpleDTO(loan.getBook()));
        }

        // puede ser null
        if (loan.getFine() != null) {
            dto.setFine(fineMapper.toSimpleDTO(loan.getFine()));
        }

        // audit
        dto.setCreatedAt(loan.getCreatedAt());
        dto.setUpdatedAt(loan.getUpdatedAt());

        return dto;
    }

    // SIMPLE
    public LoanSimpleDTO toSimpleDTO(Loan loan) {
        if (loan == null) return null;

        LoanSimpleDTO dto = new LoanSimpleDTO();
        dto.setId(loan.getId());
        return dto;
    }

    // LIST
    public List<LoanResponseDTO> toResponseDTOList(List<Loan> loans) {
        if (loans == null) return List.of();

        return loans.stream()
                .map(this::toResponseDTO)
                .toList();
    }
}