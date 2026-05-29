package com.josue.biblioteca.dto.student;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class StudentResponseDTO {

    private Long id;
    private String studentCode;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private Boolean active;

    private Long userId;
    private String username;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}