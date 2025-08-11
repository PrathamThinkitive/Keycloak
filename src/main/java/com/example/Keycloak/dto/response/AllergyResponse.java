package com.example.Keycloak.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
public class AllergyResponse {
    private UUID uuid;
    private String allergyName;
    private String allergyCode;
    private String description;
    private LocalDate date;
}
