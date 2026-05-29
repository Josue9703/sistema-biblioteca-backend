package com.josue.biblioteca.config;

import com.josue.biblioteca.entity.Role;
import com.josue.biblioteca.entity.User;
import com.josue.biblioteca.enums.RoleName;
import com.josue.biblioteca.repositories.RoleRepository;
import com.josue.biblioteca.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class AdminInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        // Verificar si ya existe admin
        if (userRepository.existsByUsername("admin")) {
            return;
        }

        // Buscar rol admin
        Role adminRole = roleRepository.findByName(RoleName.ROLE_ADMIN).orElseThrow(() -> new RuntimeException("Admin role not found"));

        // Crear usuario admin
        User admin = new User();

        admin.setUsername("admin");
        admin.setEmail("admin@biblioteca.com");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setRole(adminRole);
        admin.setEnabled(true);

        // Guardar admin
        userRepository.save(admin);
    }
}