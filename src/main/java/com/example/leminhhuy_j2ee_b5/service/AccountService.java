package com.example.leminhhuy_j2ee_b5.service;

import com.example.leminhhuy_j2ee_b5.model.Account;
import com.example.leminhhuy_j2ee_b5.model.Role;
import com.example.leminhhuy_j2ee_b5.repository.AccountRepository;
import com.example.leminhhuy_j2ee_b5.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AccountService implements UserDetailsService, CommandLineRunner {

    private final AccountRepository accountRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AccountService(AccountRepository accountRepository,
                          RoleRepository roleRepository,
                          PasswordEncoder passwordEncoder) {
        this.accountRepository = accountRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Account account = accountRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        Set<SimpleGrantedAuthority> authorities = account.getRoles().stream()
                .map(r -> new SimpleGrantedAuthority("ROLE_" + r.getName()))
                .collect(Collectors.toSet());

        return new User(account.getUsername(), account.getPassword(), authorities);
    }

    @Override
    public void run(String... args) {
        if (roleRepository.count() == 0) {
            Role userRole = roleRepository.save(new Role("USER"));
            Role adminRole = roleRepository.save(new Role("ADMIN"));

            Account admin = new Account("admin", passwordEncoder.encode("admin123"));
            admin.getRoles().add(adminRole);
            accountRepository.save(admin);

            Account user = new Account("user", passwordEncoder.encode("123456"));
            user.getRoles().add(userRole);
            accountRepository.save(user);
        }
    }

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }
}
