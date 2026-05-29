package com.josue.biblioteca.service;

import com.josue.biblioteca.dto.student.StudentCreateDTO;
import com.josue.biblioteca.dto.student.StudentResponseDTO;
import com.josue.biblioteca.dto.student.StudentUpdateDTO;

import java.util.List;

public interface StudentService {

    List<StudentResponseDTO> findAll();

    StudentResponseDTO findById(Long id);

    StudentResponseDTO save(StudentCreateDTO dto);

    StudentResponseDTO update(Long id, StudentUpdateDTO dto);

    boolean existsByEmail(String email);

}