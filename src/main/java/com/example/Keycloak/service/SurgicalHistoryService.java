package com.example.Keycloak.service;

import com.example.Keycloak.dto.request.SurgicalHistoryRequest;
import com.example.Keycloak.dto.response.SurgicalHistoryResponse;

import java.util.List;
import java.util.UUID;

public interface SurgicalHistoryService {
    SurgicalHistoryResponse create(SurgicalHistoryRequest request);
    SurgicalHistoryResponse update(UUID uuid, SurgicalHistoryRequest request);
    void delete(UUID uuid);
    List<SurgicalHistoryResponse> getByPatientUuid(UUID patientUuid);
}
