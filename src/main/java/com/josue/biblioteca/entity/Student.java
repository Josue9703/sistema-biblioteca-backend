package com.josue.biblioteca.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
@Entity
@Table(
        name = "students",
        indexes = {
                @Index(name = "idx_students_code", columnList = "student_code"),
                @Index(name = "idx_students_email", columnList = "email")
        }
)
public class Student extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El código del estudiante es obligatorio")
    @Size(max = 8)
    @Column(name = "student_code", nullable = false, unique = true, length = 8)
    private String studentCode;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100)
    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(max = 100)
    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Email(message = "El email no es válido")
    @Size(max = 150)
    @Column(length = 150, unique = true)
    private String email;

    @Size(max = 20)
    @Column(length = 20)
    private String phone;

    @Column(nullable = false)
    private Boolean active = true;

    @OneToMany(mappedBy = "student", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Loan> loans;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", unique = true)
    private User user;
}
