package com.example.Keycloak.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class SocialHistoryResponse {
    private UUID uuid;
    private String occupation;
    private String education;
    private Boolean disabled;
    private String placeOfEmployment;
    private UUID patientUuid;
}
