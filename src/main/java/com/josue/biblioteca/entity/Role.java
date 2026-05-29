package com.josue.biblioteca.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.josue.biblioteca.enums.RoleName;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(
        name = "roles",
        indexes = {
                @Index(name = "idx_roles_name", columnList = "name")
        }
)
public class Role extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true, length = 50)
    private RoleName name;

    @OneToMany(mappedBy = "role")
    @JsonIgnore
    private Set<User> users;

}