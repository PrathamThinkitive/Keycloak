package com.example.Keycloak.service;

import com.example.Keycloak.entity.UserEntity;

import java.util.List;

public interface UserService {

    UserEntity addUser(UserEntity userEntity);

    List<UserEntity> getAllUsers();
}
