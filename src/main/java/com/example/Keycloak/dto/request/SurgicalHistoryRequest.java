package com.example.Keycloak.dto.request;

import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class SurgicalHistoryRequest {
    private String surgeryName;
    private String description;
    private LocalDate localDate;
    private UUID patientUuid;
}
