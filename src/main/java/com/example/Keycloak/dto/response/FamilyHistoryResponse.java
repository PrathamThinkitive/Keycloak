package com.example.Keycloak.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class FamilyHistoryResponse {
    private UUID uuid;
    private boolean married;
    private String spouseName;
    private String spouseOccupation;
    private boolean hasChildren;
    private int sons;
    private int daughters;
    private boolean previousDivorce;
    private UUID patientUuid;
}
