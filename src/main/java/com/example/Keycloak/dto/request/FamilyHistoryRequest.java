package com.example.Keycloak.dto.request;

import lombok.Data;

import java.util.UUID;

@Data
public class FamilyHistoryRequest {
    private boolean married;
    private String spouseName;
    private String spouseOccupation;
    private boolean hasChildren;
    private int sons;
    private int daughters;
    private boolean previousDivorce;
    private UUID patientUuid;
}
