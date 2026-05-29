package com.josue.biblioteca.mapper;

import com.josue.biblioteca.dto.student.*;
import com.josue.biblioteca.entity.Student;
import com.josue.biblioteca.entity.User;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StudentMapper {

    // CREATE
    public Student toEntity(StudentCreateDTO dto) {
        if (dto == null) return null;

        Student student = new Student();

        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());
        student.setPhone(dto.getPhone());

        student.setActive(true);

        return student;
    }

    // UPDATE
    public void updateEntity(StudentUpdateDTO dto, Student student, User user) {
        if (dto == null || student == null) return;

        if (dto.getFirstName() != null) {
            student.setFirstName(dto.getFirstName());
        }

        if (dto.getLastName() != null) {
            student.setLastName(dto.getLastName());
        }

        if (dto.getEmail() != null) {
            student.setEmail(dto.getEmail());
        }

        if (dto.getPhone() != null) {
            student.setPhone(dto.getPhone());
        }

        if (dto.getActive() != null) {
            student.setActive(dto.getActive());
        }

        if (user != null) {
            student.setUser(user);
        }
    }

    // RESPONSE
    public StudentResponseDTO toResponseDTO(Student student) {
        if (student == null) return null;

        StudentResponseDTO dto = new StudentResponseDTO();

        dto.setId(student.getId());
        dto.setStudentCode(student.getStudentCode());
        dto.setFirstName(student.getFirstName());
        dto.setLastName(student.getLastName());
        dto.setEmail(student.getEmail());
        dto.setPhone(student.getPhone());
        dto.setActive(student.getActive());

        if (student.getUser() != null) {
            dto.setUserId(student.getUser().getId());
            dto.setUsername(student.getUser().getUsername());
        }

        dto.setCreatedAt(student.getCreatedAt());
        dto.setUpdatedAt(student.getUpdatedAt());

        return dto;
    }

    // SIMPLE
    public StudentSimpleDTO toSimpleDTO(Student student) {
        if (student == null) return null;

        StudentSimpleDTO dto = new StudentSimpleDTO();

        dto.setId(student.getId());
        dto.setStudentCode(student.getStudentCode());
        dto.setFirstName(student.getFirstName());
        dto.setLastName(student.getLastName());

        return dto;
    }

    // LIST
    public List<StudentResponseDTO> toResponseList(List<Student> students) {
        return students.stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public List<StudentSimpleDTO> toSimpleList(List<Student> students) {
        return students.stream()
                .map(this::toSimpleDTO)
                .toList();
    }
}