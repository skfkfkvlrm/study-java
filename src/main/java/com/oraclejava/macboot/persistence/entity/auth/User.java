package com.oraclejava.macboot.persistence.entity.auth;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Entity
@Data
@Table(name = "app_user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private boolean active;
    @ManyToMany
    @JoinTable(name = "USER_ROLES")
    private Set<Role> roles;
}
