package com.josue.biblioteca.service.impl;

import com.josue.biblioteca.dto.loan.LoanCreateDTO;
import com.josue.biblioteca.dto.loan.LoanResponseDTO;
import com.josue.biblioteca.dto.loan.LoanStatsDTO;
import com.josue.biblioteca.dto.loan.RecentLoanDTO;
import com.josue.biblioteca.entity.Book;
import com.josue.biblioteca.entity.Loan;
import com.josue.biblioteca.entity.Student;
import com.josue.biblioteca.enums.LoanStatus;
import com.josue.biblioteca.exception.BadRequestException;
import com.josue.biblioteca.exception.ResourceNotFoundException;
import com.josue.biblioteca.mapper.LoanMapper;
import com.josue.biblioteca.repositories.BookRepository;
import com.josue.biblioteca.repositories.LoanRepository;
import com.josue.biblioteca.repositories.StudentRepository;
import com.josue.biblioteca.service.FineService;
import com.josue.biblioteca.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.temporal.ChronoUnit;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepository;
    private final StudentRepository studentRepository;
    private final BookRepository bookRepository;
    private final FineService fineService;
    private final LoanMapper loanMapper;

    // =========================
    // FIND ALL
    // =========================
    @Override
    @Transactional(readOnly = true)
    public List<LoanResponseDTO> findAll() {
        List<Loan> loans = loanRepository.findAll();
        return loanMapper.toResponseDTOList(loans);
    }

    // =========================
    // FIND BY ID
    // =========================
    @Override
    @Transactional(readOnly = true)
    public LoanResponseDTO findById(Long id) {
        Loan loan = findLoanOrThrow(id);
        return loanMapper.toResponseDTO(loan);
    }

    // =========================
    // BORROW BOOK
    // =========================
    @Override
    public LoanResponseDTO borrowBook(LoanCreateDTO dto) {

        Student student = findStudentOrThrow(dto.getStudentId());

        if (!student.getActive()) {
            throw new BadRequestException("Student is not active");
        }

        long activeLoans = loanRepository.countByStudentIdAndStatus(dto.getStudentId(), LoanStatus.BORROWED);

        if (activeLoans >= 3) {
            throw new BadRequestException("Student reached maximum number of active loans");
        }

        Book book = findBookOrThrow(dto.getBookId());

        if (book.getStockAvailable() <= 0) {
            throw new BadRequestException("No copies available for this book");
        }

        Loan loan = loanMapper.toEntity(dto, student, book);
        book.setStockAvailable(book.getStockAvailable() - 1);
        bookRepository.save(book);
        Loan saved = loanRepository.save(loan);
        return loanMapper.toResponseDTO(saved);
    }

    // =========================
    // RETURN BOOK
    // =========================
    @Override
    public LoanResponseDTO returnBook(Long loanId) {

        Loan loan = findLoanOrThrow(loanId);

        if (!loan.isActive()) {
            throw new BadRequestException("This loan is not active");
        }

        LocalDate returnDate = LocalDate.now();
        loan.setActualReturnDate(returnDate);
        loan.setStatus(LoanStatus.RETURNED);
        Book book = loan.getBook();
        book.setStockAvailable(book.getStockAvailable() + 1);
        bookRepository.save(book);

        if (returnDate.isAfter(loan.getExpectedReturnDate())) {

            long daysLate = ChronoUnit.DAYS.between(loan.getExpectedReturnDate(), returnDate);
            fineService.createFine(loan, (int) daysLate);
        }

        Loan updated = loanRepository.save(loan);
        return loanMapper.toResponseDTO(updated);
    }

    // =========================
    // FIND BY STUDENT
    // =========================
    @Override
    @Transactional(readOnly = true)
    public List<LoanResponseDTO> findLoansByStudent(Long studentId) {

        return loanMapper.toResponseDTOList(loanRepository.findByStudentId(studentId));
    }

    // =========================
    // OVERDUE LOANS
    // =========================
    @Override
    @Transactional(readOnly = true)
    public List<LoanResponseDTO> findOverdueLoans() {
        return loanMapper.toResponseDTOList(loanRepository.findByStatusAndExpectedReturnDateBefore(LoanStatus.BORROWED, LocalDate.now()));
    }

    // =========================
    // FIND LOANS BY USERNAME
    // =========================
    @Override
    @Transactional(readOnly = true)
    public List<LoanResponseDTO> findLoansByUsername(String username) {

        System.out.println("USERNAME AUTH: " + username);

        Student student = studentRepository.findByUsername(username).orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        return loanMapper.toResponseDTOList(loanRepository.findByStudentId(student.getId()));
    }

    // =========================
    // FIND LOANS BY STUDENT
    // =========================
    @Override
    public List<LoanResponseDTO> findLoansByStudent(String studentCode) {

        Student student = studentRepository.findByStudentCode(studentCode).orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        List<Loan> loans = loanRepository.findByStudent(student);

        return loanMapper.toResponseDTOList(loans);
    }

    // =========================
    // LOANS PER MONTH
    // =========================
    @Override
    @Transactional(readOnly = true)
    public List<LoanStatsDTO> getLoansPerMonth() {

        List<Object[]> results = loanRepository.findLoansPerMonth();

        return results.stream().map(obj -> {

            Integer year = (Integer) obj[0];
            Integer month = (Integer) obj[1];
            Long total = (Long) obj[2];

            String mes = getMonthName(month) + " " + year;

            return new LoanStatsDTO(mes, total);

        }).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<LoanResponseDTO> getRecentLoans() {

        List<Loan> loans = loanRepository.findTop5ByOrderByLoanDateDesc();

        return loanMapper.toResponseDTOList(loans);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RecentLoanDTO> getRecentLoansDashboard() {

        return loanRepository.findRecentLoans()
                .stream()
                .map(obj -> new RecentLoanDTO(
                        (String) obj[0],
                        (String) obj[1],
                        (LocalDate) obj[2],
                        obj[3].toString()
                ))
                .toList();
    }

    // =========================
    // MÉTODOS PRIVADOS
    // =========================
    private Loan findLoanOrThrow(Long id) {
        return loanRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Loan not found with id: " + id));
    }

    private Student findStudentOrThrow(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    private Book findBookOrThrow(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
    }

    private String getMonthName(int month) {
        return switch (month) {
            case 1 -> "Ene";
            case 2 -> "Feb";
            case 3 -> "Mar";
            case 4 -> "Abr";
            case 5 -> "May";
            case 6 -> "Jun";
            case 7 -> "Jul";
            case 8 -> "Ago";
            case 9 -> "Sep";
            case 10 -> "Oct";
            case 11 -> "Nov";
            case 12 -> "Dic";
            default -> "";
        };
    }


}