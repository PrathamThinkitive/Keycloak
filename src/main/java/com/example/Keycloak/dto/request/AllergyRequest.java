package com.example.Keycloak.dto.request;

import lombok.Data;


import java.time.LocalDate;
import java.util.UUID;

@Data
public class AllergyRequest {
    private String allergyName;
    private String allergyCode;
    private String description;
    private LocalDate date;
    private UUID patientUuid;
}
