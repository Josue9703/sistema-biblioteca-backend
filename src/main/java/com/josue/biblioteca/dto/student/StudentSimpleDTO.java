package com.josue.biblioteca.dto.student;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentSimpleDTO {

    private Long id;
    private String studentCode;
    private String firstName;
    private String lastName;

}