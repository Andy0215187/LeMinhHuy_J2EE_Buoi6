package com.example.leminhhuy_j2ee_b5.repository;

import com.example.leminhhuy_j2ee_b5.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByUsername(String username);
}
