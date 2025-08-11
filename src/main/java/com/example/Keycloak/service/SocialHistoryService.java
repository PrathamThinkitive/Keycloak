package com.example.Keycloak.service;

import com.example.Keycloak.dto.request.SocialHistoryRequest;
import com.example.Keycloak.dto.response.SocialHistoryResponse;
import java.util.List;
import java.util.UUID;

public interface SocialHistoryService {
    SocialHistoryResponse create(SocialHistoryRequest request);
    SocialHistoryResponse update(UUID uuid, SocialHistoryRequest request);
    void delete(UUID uuid);
    List<SocialHistoryResponse> getByPatientUuid(UUID patientUuid);
}
