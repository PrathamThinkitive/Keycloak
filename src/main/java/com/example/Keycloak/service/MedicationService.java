package com.example.Keycloak.service;

import com.example.Keycloak.dto.request.MedicationRequest;
import com.example.Keycloak.dto.response.MedicationResponse;

import java.util.List;
import java.util.UUID;

public interface MedicationService {
    MedicationResponse createMedication(MedicationRequest request);
    MedicationResponse updateMedication(UUID uuid, MedicationRequest request);
    void deleteMedication(UUID uuid);
    List<MedicationResponse> getMedicationsByPatient(UUID patientUuid);
}