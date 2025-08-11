package com.example.Keycloak.service;

import com.example.Keycloak.entity.UserEntity;

public interface KeycloakService {
    void createUserInKeycloak(UserEntity userEntity);
} 