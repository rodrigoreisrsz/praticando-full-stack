package com.reis.demo.config;

import com.reis.demo.user.entities.Role;
import com.reis.demo.user.entities.User;
import com.reis.demo.user.repository.UserRepository;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminSeeder {

    @Value("${app.admin.email}")
    private String adminEmail;

    @Value("${app.admin.password}")
    private String adminPassword;

    @Bean
    CommandLineRunner initAdmin(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Se não houver variáveis definidas no servidor, não faz nada
            if (adminEmail.isBlank() || adminPassword.isBlank()) {
                return;
            }

            if (userRepository.findByEmail(adminEmail).isEmpty()) {
                User admin = new User(
                        "Administrador",
                        adminEmail,
                        passwordEncoder.encode(adminPassword),
                        Role.ADMIN
                );
                userRepository.save(admin);
            }
        };
    }
}
