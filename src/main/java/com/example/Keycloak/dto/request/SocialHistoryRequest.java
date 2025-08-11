package com.example.Keycloak.dto.request;

import lombok.Data;

import java.util.UUID;

@Data
public class SocialHistoryRequest {
    private String occupation;
    private String education;
    private Boolean disabled;
    private String placeOfEmployment;
    private UUID patientUuid;
}