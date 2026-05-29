package com.josue.biblioteca.enums;

public enum RoleName {

    ROLE_ADMIN("Administrador"),

    ROLE_LIBRARIAN("Bibliotecario"),

    ROLE_STUDENT("Estudiante");

    private final String displayName;

    RoleName(String displayName) {

        this.displayName = displayName;
    }

    public String getDisplayName() {

        return displayName;
    }
}