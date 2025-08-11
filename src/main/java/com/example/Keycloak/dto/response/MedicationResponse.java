package com.example.Keycloak.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
public class MedicationResponse {
    private UUID uuid;
    private String medicationName;
    private String description;
    private LocalDate date;
    private UUID patientUuid;
}
