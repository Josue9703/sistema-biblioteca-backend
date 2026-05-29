package com.josue.biblioteca.mapper;

import com.josue.biblioteca.dto.role.RoleSimpleDTO;
import com.josue.biblioteca.entity.Role;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RoleMapper {

    // =========================
    // TO SIMPLE DTO
    // =========================

    public RoleSimpleDTO toSimpleDTO(Role role) {

        if (role == null) {
            return null;
        }

        RoleSimpleDTO dto = new RoleSimpleDTO();

        dto.setId(role.getId());

        // enum -> string

        dto.setName(role.getName().name());

        dto.setDisplayName(role.getName().getDisplayName());

        return dto;
    }

    // =========================
    // TO SIMPLE DTO LIST
    // =========================

    public List<RoleSimpleDTO> toSimpleList(List<Role> roles) {

        return roles
                .stream()
                .map(this::toSimpleDTO)
                .toList();
    }
}