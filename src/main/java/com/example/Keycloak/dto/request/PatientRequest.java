package com.example.Keycloak.dto.request;

import lombok.Data;

@Data
public class PatientRequest {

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
