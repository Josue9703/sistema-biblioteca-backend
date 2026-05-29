package com.josue.biblioteca.service.impl;

import com.josue.biblioteca.dto.student.StudentCreateDTO;
import com.josue.biblioteca.dto.student.StudentResponseDTO;
import com.josue.biblioteca.dto.student.StudentUpdateDTO;
import com.josue.biblioteca.entity.Role;
import com.josue.biblioteca.entity.Student;
import com.josue.biblioteca.enums.RoleName;
import com.josue.biblioteca.exception.BadRequestException;
import com.josue.biblioteca.exception.ResourceNotFoundException;
import com.josue.biblioteca.mapper.StudentMapper;
import com.josue.biblioteca.repositories.RoleRepository;
import com.josue.biblioteca.repositories.StudentRepository;
import com.josue.biblioteca.service.StudentService;
import com.josue.biblioteca.entity.User;
import com.josue.biblioteca.repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;


    public StudentServiceImpl(StudentRepository studentRepository, StudentMapper studentMapper, UserRepository
            userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // =========================
    // FIND ALL
    // =========================
    @Override
    @Transactional(readOnly = true)
    public List<StudentResponseDTO> findAll() {
        List<Student> students = studentRepository.findAll();
        return studentMapper.toResponseList(students);
    }

    // =========================
    // FIND BY ID
    // =========================
    @Override
    @Transactional(readOnly = true)
    public StudentResponseDTO findById(Long id) {
        Student student = findStudentOrThrow(id);
        return studentMapper.toResponseDTO(student);
    }

    // =========================
    // SAVE
    // =========================
    @Override
    public StudentResponseDTO save(StudentCreateDTO dto) {

        Student student = studentMapper.toEntity(dto);

        String studentCode = generateUniqueStudentCode(
                dto.getFirstName(),
                dto.getLastName()
        );

        student.setStudentCode(studentCode);
        User user = createUserForStudent(studentCode, dto.getEmail());
        student.setUser(user);
        normalizeStudent(student);
        Student saved = studentRepository.save(student);
        return studentMapper.toResponseDTO(saved);
    }

    // =========================
    // UPDATE
    // =========================
    @Override
    public StudentResponseDTO update(Long id, StudentUpdateDTO dto) {
        Student existing = findStudentOrThrow(id);
        studentMapper.updateEntity(dto, existing, existing.getUser());

        if (dto.getEmail() != null) {
            existing.getUser().setEmail(dto.getEmail());
        }

        normalizeStudent(existing);
        Student updated = studentRepository.save(existing);
        return studentMapper.toResponseDTO(updated);
    }

    // =========================
    // EXISTS BY EMAIL
    // =========================
    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {

        return studentRepository.existsByEmailIgnoreCase(email);
    }

    // =========================
    // MÉTODOS PRIVADOS
    // =========================

    private Student findStudentOrThrow(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    private void normalizeStudent(Student student) {

        student.setStudentCode(normalizeCode(student.getStudentCode()));

        if (student.getEmail() != null) {
            student.setEmail(student.getEmail().trim().toLowerCase());
        }

        if (student.getFirstName() != null) {
            student.setFirstName(normalizeName(student.getFirstName()));
        }

        if (student.getLastName() != null) {
            student.setLastName(normalizeName(student.getLastName()));
        }
    }

    private String normalizeCode(String code) {

        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Student code cannot be empty");
        }

        return code.trim().toUpperCase();
    }

    private String generateStudentCode(String firstName, String lastName) {

        if (firstName == null || firstName.isBlank()) {
            throw new BadRequestException("First name cannot be empty");
        }

        if (lastName == null || lastName.isBlank()) {
            throw new BadRequestException("Last name cannot be empty");
        }

        String firstLetterName = firstName.substring(0, 1).toUpperCase();
        String firstLetterLastName = lastName.substring(0, 1).toUpperCase();
        String year = String.valueOf(java.time.LocalDate.now().getYear()).substring(2);
        int random = (int) (Math.random() * 9000) + 1000;
        return firstLetterName + firstLetterLastName + year + random;
    }

    private String generateUniqueStudentCode(String firstName, String lastName) {

        String code;

        do {
            code = generateStudentCode(firstName, lastName);
        } while (studentRepository.existsByStudentCodeIgnoreCase(code));

        return code;
    }

    private String normalizeName(String value) {
        if (value == null) return null;

        value = value.trim().toLowerCase();

        return value.substring(0, 1).toUpperCase() + value.substring(1);
    }

    private User createUserForStudent(String studentCode, String email) {

        String reversedPassword = new StringBuilder(studentCode).reverse().toString();

        User user = new User();

        user.setUsername(studentCode);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(reversedPassword));
        user.setEnabled(true);

        Role role = roleRepository.findByName(RoleName.ROLE_STUDENT).orElseThrow(() -> new ResourceNotFoundException("Role not found"));

        user.setRole(role);

        return userRepository.save(user);
    }
}