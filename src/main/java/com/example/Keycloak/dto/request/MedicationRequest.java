package com.example.Keycloak.dto.request;

import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class MedicationRequest {
    private String medicationName;
    private String description;
    private LocalDate date;
    private UUID patientUuid;
}
