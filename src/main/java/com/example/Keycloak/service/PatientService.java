package com.example.Keycloak.service;

import com.example.Keycloak.dto.request.PatientRequest;
import com.example.Keycloak.dto.response.PatientResponse;
import com.example.Keycloak.entity.Patient;
import java.util.List;
import java.util.UUID;

public interface PatientService {
    PatientResponse createPatient(PatientRequest request);
    PatientResponse getPatientByUuid(UUID uuid);
    List<PatientResponse> getAllPatients();
    PatientResponse updatePatient(UUID uuid, PatientRequest request);
    void deletePatient(UUID uuid);
} 