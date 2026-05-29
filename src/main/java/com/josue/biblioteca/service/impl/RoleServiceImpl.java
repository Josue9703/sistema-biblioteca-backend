package com.josue.biblioteca.service.impl;

import com.josue.biblioteca.dto.role.RoleSimpleDTO;
import com.josue.biblioteca.entity.Role;
import com.josue.biblioteca.mapper.RoleMapper;
import com.josue.biblioteca.repositories.RoleRepository;
import com.josue.biblioteca.service.RoleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    public RoleServiceImpl(RoleRepository roleRepository, RoleMapper roleMapper) {
        this.roleRepository = roleRepository;
        this.roleMapper = roleMapper;
    }

    // =========================
    // FIND ALL
    // =========================

    @Override
    @Transactional(readOnly = true)
    public List<RoleSimpleDTO> findAll() {
        List<Role> roles = roleRepository.findAll();
        return roleMapper.toSimpleList(roles);
    }
}