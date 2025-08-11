package com.example.Keycloak.service.impl;

import com.example.Keycloak.entity.UserEntity;
import com.example.Keycloak.repository.UserRepository;
import com.example.Keycloak.service.KeycloakService;
import com.example.Keycloak.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Slf4j
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private KeycloakService keycloakService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public UserEntity addUser(UserEntity userEntity) {
        // Check if email already exists
        if (userRepository.existsByEmail(userEntity.getEmail())) {
            log.error("Email already exists: {}", userEntity.getEmail());
            throw new RuntimeException("Email already exists");
        }

        // Check if username already exists
        if (userRepository.existsByUserName(userEntity.getUserName())) {
            log.error("Username already exists: {}", userEntity.getUserName());
            throw new RuntimeException("Username already exists");
        }

        try {
            // Store the raw password temporarily for Keycloak
            String rawPassword = userEntity.getPassword();

            // Encode the password for database storage
            userEntity.setPassword(passwordEncoder.encode(rawPassword));

            // Save user to local database
            UserEntity savedUser = userRepository.save(userEntity);

            // Create a clone of the user with the raw password for Keycloak
            UserEntity keycloakUser = new UserEntity();
            keycloakUser.setFirstName(savedUser.getFirstName());
            keycloakUser.setLastName(savedUser.getLastName());
            keycloakUser.setEmail(savedUser.getEmail());
            keycloakUser.setUserName(savedUser.getUserName());
            keycloakUser.setPassword(rawPassword); // Use raw password for Keycloak

            // Create user in Keycloak
            log.info("Creating user in Keycloak: {}", savedUser.getUserName());
            keycloakService.createUserInKeycloak(keycloakUser);

            log.info("User created successfully: {}", savedUser.getUserName());
            return savedUser;

        } catch (Exception e) {
            log.error("Error creating user", e);
            try {
                userRepository.delete(userEntity);
                log.info("Rolled back user creation in database");
            } catch (Exception rollbackEx) {
                log.error("Failed to rollback user creation", rollbackEx);
            }

            throw new RuntimeException("Failed to create user: " + e.getMessage(), e);
        }
    }
    @Override
    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }
}
