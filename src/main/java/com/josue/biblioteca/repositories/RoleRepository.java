package com.josue.biblioteca.repositories;

import com.josue.biblioteca.entity.Role;
import com.josue.biblioteca.enums.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(RoleName name);

}