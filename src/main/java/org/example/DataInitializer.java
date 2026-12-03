
package org.example;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@Profile("staging")
public class DataInitializer {

    @Bean
    CommandLineRunner initializeUsers(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            @Value("${TEST_OWNER_PASSWORD:}") String ownerPassword,
            @Value("${TEST_FINANCE_PASSWORD:}") String financePassword,
            @Value("${TEST_ACCOUNTANT_PASSWORD:}") String accountantPassword,
            @Value("${TEST_COLLECTOR_PASSWORD:}") String collectorPassword,
            @Value("${TEST_READONLY_PASSWORD:}") String readonlyPassword) {

        return args -> {

            createUser(userRepository, passwordEncoder,
                    "owner@paytrack.com", Role.OWNER, ownerPassword);

            createUser(userRepository, passwordEncoder,
                    "finance@paytrack.com", Role.FINANCE_MANAGER, financePassword);

            createUser(userRepository, passwordEncoder,
                    "accountant@paytrack.com", Role.ACCOUNTANT, accountantPassword);

            createUser(userRepository, passwordEncoder,
                    "collector@paytrack.com", Role.COLLECTOR, collectorPassword);

            createUser(userRepository, passwordEncoder,
                    "readonly@paytrack.com", Role.READ_ONLY, readonlyPassword);
        };
    }

    private void createUser(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            String email,
            Role role,
            String rawPassword) {

        if (rawPassword == null || rawPassword.isBlank()) {
            throw new IllegalStateException(
                    "Missing staging password for " + email);
        }

        if (userRepository.findByEmail(email).isEmpty()) {

            User user = new User(
                    email,
                    passwordEncoder.encode(rawPassword),
                    role
            );

            userRepository.save(user);
            System.out.println("Created staging test user: " + email);
        }
    }
}
