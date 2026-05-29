package com.josue.biblioteca.service.impl;

import com.josue.biblioteca.dto.auth.LoginRequestDTO;
import com.josue.biblioteca.dto.auth.LoginResponseDTO;
import com.josue.biblioteca.dto.auth.RegisterRequestDTO;
import com.josue.biblioteca.dto.user.UserResponseDTO;
import com.josue.biblioteca.entity.Role;
import com.josue.biblioteca.entity.User;
import com.josue.biblioteca.enums.RoleName;
import com.josue.biblioteca.exception.BadRequestException;
import com.josue.biblioteca.mapper.UserMapper;
import com.josue.biblioteca.repositories.RoleRepository;
import com.josue.biblioteca.repositories.UserRepository;
import com.josue.biblioteca.security.JwtService;
import com.josue.biblioteca.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final JwtService jwtService;
    private final RoleRepository roleRepository;

    // =========================
    // 🔐 LOGIN
    // =========================
    @Override
    public LoginResponseDTO login(LoginRequestDTO request) {

        // Buscar usuario
        User user = userRepository.findByUsername(request.getUsername()).orElseThrow(() -> new BadRequestException("Invalid username or password"));

        // Validar contraseña
        boolean passwordMatches = passwordEncoder.matches(request.getPassword(), user.getPassword());

        // Si contraseña incorrecta
        if (!passwordMatches) {
            throw new BadRequestException("Invalid username or password");
        }

        // Validar usuario activo
        if (!user.getEnabled()) {
            throw new BadRequestException("User is disabled");
        }

        // Convertir usuario a DTO
        UserResponseDTO userDTO = userMapper.toResponseDTO(user);

        // Crear respuesta
        LoginResponseDTO response = new LoginResponseDTO();

        // Generar token JWT
        String token = jwtService.generateToken(user.getUsername());

        response.setToken(token);
        response.setUser(userDTO);

        // Retornar respuesta
        return response;
    }

    // =========================
    // 📝 REGISTER
    // =========================
    @Override
    public LoginResponseDTO register(RegisterRequestDTO request) {

        // Validar username existente
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BadRequestException("Username already exists");
        }

        // Validar email existente
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already exists");
        }

        // Buscar rol por defecto (STUDENT)
        Role role = roleRepository.findByName(RoleName.ROLE_STUDENT).orElseThrow(() -> new BadRequestException("Role not found"));

        // Crear usuario
        User user = new User();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());

        // 🔐 Encriptar contraseña
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // Asignar rol
        user.setRole(role);

        // Usuario activo por defecto
        user.setEnabled(true);

        // Guardar usuario
        User saved = userRepository.save(user);

        // Generar token
        String token = jwtService.generateToken(saved.getUsername());

        // Convertir a DTO
        UserResponseDTO userDTO = userMapper.toResponseDTO(saved);

        // Crear respuesta
        LoginResponseDTO response = new LoginResponseDTO();

        response.setToken(token);
        response.setUser(userDTO);

        // Retornar respuesta
        return response;
    }
}