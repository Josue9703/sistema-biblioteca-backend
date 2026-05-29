package com.josue.biblioteca.repositories;

import com.josue.biblioteca.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByStudentCode(String studentCode);

    Optional<Student> findByUserId(Long userId);

    Optional<Student> findByStudentCodeIgnoreCase(String studentCode);

    boolean existsByUserIdAndIdNot(Long userId, Long id);

    boolean existsByStudentCodeIgnoreCase(String studentCode);

    @Query("""
       SELECT s 
       FROM Student s 
       JOIN FETCH s.user u 
       WHERE u.username = :username
       """)
    Optional<Student> findByUsername(@Param("username") String username);

    boolean existsByEmailIgnoreCase(String email);

}