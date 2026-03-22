package com.example.leminhhuy_j2ee_b5.repository;

import com.example.leminhhuy_j2ee_b5.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}
