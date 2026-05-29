package com.josue.biblioteca.mapper;

import com.josue.biblioteca.dto.fine.*;
import com.josue.biblioteca.dto.loan.LoanSimpleDTO;
import com.josue.biblioteca.entity.Fine;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FineMapper {

    // RESPONSE
    public FineResponseDTO toResponseDTO(Fine fine) {
        if (fine == null) return null;

        FineResponseDTO dto = new FineResponseDTO();

        // basic
        dto.setId(fine.getId());
        dto.setDaysOverdue(fine.getDaysOverdue());
        dto.setAmount(fine.getAmount());
        dto.setPaid(fine.getPaid());
        dto.setGeneratedDate(fine.getGeneratedDate());

        // relación con Loan
        if (fine.getLoan() != null) {
            LoanSimpleDTO loanDTO = new LoanSimpleDTO();
            loanDTO.setId(fine.getLoan().getId());
            dto.setLoan(loanDTO);
        }

        // audit
        dto.setCreatedAt(fine.getCreatedAt());
        dto.setUpdatedAt(fine.getUpdatedAt());

        return dto;
    }

    // SIMPLE
    public FineSimpleDTO toSimpleDTO(Fine fine) {
        if (fine == null) return null;

        FineSimpleDTO dto = new FineSimpleDTO();

        dto.setId(fine.getId());
        dto.setAmount(fine.getAmount());
        dto.setPaid(fine.getPaid());

        return dto;
    }

    // LIST
    public List<FineResponseDTO> toResponseDTOList(List<Fine> fines) {
        if (fines == null) return List.of();

        return fines.stream()
                .map(this::toResponseDTO)
                .toList();
    }
}