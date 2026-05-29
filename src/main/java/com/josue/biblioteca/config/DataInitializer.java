package com.josue.biblioteca.config;

import com.josue.biblioteca.entity.Role;
import com.josue.biblioteca.enums.RoleName;
import com.josue.biblioteca.repositories.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    // Inyectamos repositorio de roles
    private final RoleRepository roleRepository;

    // Este metodo se ejecuta al iniciar la aplicación
    @Override
    public void run(String... args) {

        // Crear rol ADMIN si no existe
        createRoleIfNotFound(RoleName.ROLE_ADMIN);

        // Crear rol LIBRARIAN si no existe
        createRoleIfNotFound(RoleName.ROLE_LIBRARIAN);

        // Crear rol STUDENT si no existe
        createRoleIfNotFound(RoleName.ROLE_STUDENT);
    }

    // =========================
    // METODO PRIVADO
    // =========================
    private void createRoleIfNotFound(RoleName roleName) {

        // Verifica si el rol existe
        boolean exists = roleRepository.findByName(roleName).isPresent();

        // Si no existe lo crea
        if (!exists) {

            Role role = new Role();

            role.setName(roleName);

            roleRepository.save(role);
        }
    }
}