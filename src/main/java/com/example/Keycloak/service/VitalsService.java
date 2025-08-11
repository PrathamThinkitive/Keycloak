package com.example.Keycloak.service;

import com.example.Keycloak.dto.request.VitalsRequest;
import com.example.Keycloak.dto.response.VitalsResponse;

import java.util.List;
import java.util.UUID;

public interface VitalsService {
    VitalsResponse create(VitalsRequest request);
    VitalsResponse update(UUID uuid, VitalsRequest request);
    void delete(UUID uuid);
    List<VitalsResponse> getByPatientUuid(UUID patientUuid);
}
