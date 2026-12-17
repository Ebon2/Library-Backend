package com.rojas.library.users.infrastructure.config;

import com.rojas.library.users.application.port.out.UserRepository;
import com.rojas.library.users.domain.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (!userRepository.existsByUsername("angel")) {
                var passwordHash = passwordEncoder.encode("ebon2100");
                var adminUser = User.newUser("angel", "angel@library.com", passwordHash);
                adminUser.setAsAdmin();
                userRepository.saveUser(adminUser);
            }
        };
    }
}