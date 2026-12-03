package org.example;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initializeUsers(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            createUser(userRepository, passwordEncoder,
                    "owner@paytrack.com", Role.OWNER);

            createUser(userRepository, passwordEncoder,
                    "finance@paytrack.com", Role.FINANCE_MANAGER);

            createUser(userRepository, passwordEncoder,
                    "accountant@paytrack.com", Role.ACCOUNTANT);

            createUser(userRepository, passwordEncoder,
                    "collector@paytrack.com", Role.COLLECTOR);

            createUser(userRepository, passwordEncoder,
                    "readonly@paytrack.com", Role.READ_ONLY);
        };
    }

    private void createUser(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            String email,
            Role role) {

        if (userRepository.findByEmail(email).isEmpty()) {

            User user = new User(
                    email,
                    passwordEncoder.encode("Test@12345"),
                    role
            );

            userRepository.save(user);
            System.out.println("Created test user: " + email);
        }
    }
}