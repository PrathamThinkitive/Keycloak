package com.example.Keycloak.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
public class SurgicalHistoryResponse {
    private UUID uuid;
    private String surgeryName;
    private String description;
    private LocalDate localDate;
    private UUID patientUuid;
}
