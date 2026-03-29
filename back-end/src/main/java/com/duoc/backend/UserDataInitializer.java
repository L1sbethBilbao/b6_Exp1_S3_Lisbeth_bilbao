package com.duoc.backend;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Garantiza al menos tres usuarios en BD para login/JWT (solo crea si no existen).
 */
@Component
@Order(1)
public class UserDataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserDataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        createUserIfMissing("admin", "admin@duoc.cl", "Admin123!");
        createUserIfMissing("operador1", "operador1@duoc.cl", "Operador123!");
        createUserIfMissing("operador2", "operador2@duoc.cl", "Operador123!");
    }

    private void createUserIfMissing(String username, String email, String rawPassword) {
        if (userRepository.findByUsername(username) != null) {
            return;
        }
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(rawPassword));
        userRepository.save(user);
    }
}
