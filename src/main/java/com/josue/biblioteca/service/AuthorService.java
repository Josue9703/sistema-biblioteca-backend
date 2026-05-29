package com.josue.biblioteca.service;

import com.josue.biblioteca.dto.author.AuthorCreateDTO;
import com.josue.biblioteca.dto.author.AuthorResponseDTO;
import com.josue.biblioteca.dto.author.AuthorUpdateDTO;
import java.util.List;

public interface AuthorService {

    List<AuthorResponseDTO> findAll();

    AuthorResponseDTO findById(Integer id);

    AuthorResponseDTO save(AuthorCreateDTO dto);

    AuthorResponseDTO update(Integer id, AuthorUpdateDTO dto);

}