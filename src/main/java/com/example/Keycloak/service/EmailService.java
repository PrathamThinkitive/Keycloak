package com.example.Keycloak.service;

public interface EmailService {
    void sendEmail(String to, String subject, String body);
}
