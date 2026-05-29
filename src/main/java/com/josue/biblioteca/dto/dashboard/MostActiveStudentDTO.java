package com.josue.biblioteca.dto.dashboard;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MostActiveStudentDTO {

    private Long studentId;
    private String studentCode;
    private String firstName;
    private String lastName;
    private Long totalLoans;

}