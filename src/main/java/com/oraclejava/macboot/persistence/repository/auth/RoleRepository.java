package com.oraclejava.macboot.persistence.repository.auth;

import com.oraclejava.macboot.persistence.entity.auth.Role;
import com.oraclejava.macboot.persistence.entity.auth.RoleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {
    Optional<Role> findByRole(RoleType role);
}
