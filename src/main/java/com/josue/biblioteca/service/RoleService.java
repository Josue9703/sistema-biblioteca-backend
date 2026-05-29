package com.josue.biblioteca.service;
import com.josue.biblioteca.dto.role.RoleSimpleDTO;
import java.util.List;

public interface RoleService {

    List<RoleSimpleDTO> findAll();
}
