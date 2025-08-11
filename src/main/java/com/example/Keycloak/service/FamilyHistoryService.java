package com.example.Keycloak.service;

import com.example.Keycloak.dto.request.FamilyHistoryRequest;
import com.example.Keycloak.dto.response.FamilyHistoryResponse;

import java.util.List;
import java.util.UUID;

public interface FamilyHistoryService {
    FamilyHistoryResponse create(FamilyHistoryRequest request);
    FamilyHistoryResponse update(UUID uuid, FamilyHistoryRequest request);
    void delete(UUID uuid);
    List<FamilyHistoryResponse> getByPatientUuid(UUID patientUuid);
}
