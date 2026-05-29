package com.josue.biblioteca.dto.book;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookSimpleDTO {

    private Long id;
    private String title;
    private String isbn;

}