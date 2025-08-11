package com.example.Keycloak.dto.request;

import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class VitalsRequest {
    private String height;
    private String heightUnitOfMeasure;
    private String weight;
    private String weightUnitOfMeasure;
    private LocalDate date;
    private UUID patientUuid;
}
