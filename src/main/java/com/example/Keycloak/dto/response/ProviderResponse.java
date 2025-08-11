package com.example.Keycloak.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class ProviderResponse {

    private UUID uuid;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String dob;
    private String gender;
    private String npi;
    private String spi;
    private String addressLine1;
    private String addressLine2;
    private String state;
    private String city;
    private String postalCode;
    private String userName;
}
