package com.josue.biblioteca.service.impl;

import com.josue.biblioteca.dto.user.*;
import com.josue.biblioteca.entity.Role;
import com.josue.biblioteca.entity.User;
import com.josue.biblioteca.enums.RoleName;
import com.josue.biblioteca.exception.BadRequestException;
import com.josue.biblioteca.exception.ResourceNotFoundException;
import com.josue.biblioteca.mapper.UserMapper;
import com.josue.biblioteca.repositories.RoleRepository;
import com.josue.biblioteca.repositories.UserRepository;
import com.josue.biblioteca.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    // =========================
    // FIND ALL
    // =========================
    @Override
    @Transactional(readOnly = true)
    public List<UserResponseDTO> findAll() {
        List<User> users = userRepository.findAll();
        return userMapper.toResponseDTOList(users);
    }

    // =========================
    // FIND BY ID
    // =========================
    @Override
    @Transactional(readOnly = true)
    public UserResponseDTO findById(Long id) {
        User user = findUserOrThrow(id);
        return userMapper.toResponseDTO(user);
    }

    // =========================
    // FIND BY USERNAME
    // =========================
    @Override
    @Transactional(readOnly = true)
    public UserResponseDTO findByUsername(String username) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new ResourceNotFoundException("User not found with username: " + username));
        return userMapper.toResponseDTO(user);
    }

    // =========================
    // SAVE (CREAR USUARIO)
    // =========================
    @Override
    public UserResponseDTO save(UserCreateDTO dto) {

        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new BadRequestException("Username already exists");
        }

        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new BadRequestException("Email already exists");
        }

        Role role = roleRepository.findById(dto.getRoleId()).orElseThrow(() -> new ResourceNotFoundException("Role not found"));
        User user = userMapper.toEntity(dto, role);
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        User saved = userRepository.save(user);
        return userMapper.toResponseDTO(saved);
    }

    // =========================
    // UPDATE
    // =========================
    @Override
    public UserResponseDTO update(Long id, UserUpdateDTO dto) {
        User user = findUserOrThrow(id);

        if (dto.getEmail() != null && userRepository.existsByEmail(dto.getEmail()) && !dto.getEmail().equals(user.getEmail())) {
            throw new BadRequestException("Email already exists");
        }

        Role role = null;

        if (dto.getRoleId() != null) {
            role = roleRepository.findById(dto.getRoleId()).orElseThrow(() -> new ResourceNotFoundException("Role not found"));}
        userMapper.updateEntity(dto, user, role);

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            String encodedPassword = passwordEncoder.encode(dto.getPassword());
            user.setPassword(encodedPassword);
        }

        User updated = userRepository.save(user);
        return userMapper.toResponseDTO(updated);
    }

    // =========================
    // ASSIGN ROLE
    // =========================
    @Override
    public UserResponseDTO assignRole(Long userId, String roleName) {
        User user = findUserOrThrow(userId);
        RoleName roleEnum;

        try {
            roleEnum = RoleName.valueOf(roleName.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid role name: " + roleName);
        }

        Role role = roleRepository.findByName(roleEnum).orElseThrow(() -> new ResourceNotFoundException("Role not found"));

        if (user.getRole().getName().equals(roleEnum)) {
            throw new BadRequestException("User already has this role");
        }

        user.setRole(role);
        User updated = userRepository.save(user);
        return userMapper.toResponseDTO(updated);
    }

    // =========================
    // DISABLE USER (SOFT DELETE)
    // =========================
    @Override
    public UserResponseDTO disableUser(Long id) {
        User user = findUserOrThrow(id);

        if (!user.getEnabled()) {
            throw new BadRequestException("User already disabled");
        }

        user.setEnabled(false);
        User updated = userRepository.save(user);
        return userMapper.toResponseDTO(updated);
    }

    // =========================
    // ENABLE USER
    // =========================
    @Override
    public UserResponseDTO enableUser(Long id) {
        User user = findUserOrThrow(id);

        if (user.getEnabled()) {
            throw new BadRequestException("User already enabled");
        }

        user.setEnabled(true);
        User updated = userRepository.save(user);
        return userMapper.toResponseDTO(updated);
    }

    // =========================
    // EXISTS BY USERNAME
    // =========================
    @Override
    @Transactional(readOnly = true)
    public boolean existsByUsername(String username) {

        return userRepository.existsByUsername(username);

    }

    // =========================
    // EXISTS BY EMAIL
    // =========================
    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {

        return userRepository.existsByEmail(email);

    }

    // =========================
    // MÉTODOS PRIVADOS
    // =========================
    private User findUserOrThrow(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }
}