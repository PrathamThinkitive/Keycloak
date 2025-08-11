package com.example.Keycloak.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
public class VitalsResponse {
    private UUID uuid;
    private String height;
    private String heightUnitOfMeasure;
    private String weight;
    private String weightUnitOfMeasure;
    private LocalDate date;
    private UUID patientUuid;
}
