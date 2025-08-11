package com.example.Keycloak.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class PatientResponse {
    private UUID uuid;

    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String dob;
    private String gender;

    private String ssn;
    private String accountNo;
    private String address;
    private String state;
    private String city;
    private String postalCode;
}