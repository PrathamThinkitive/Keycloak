package com.example.Keycloak.service;

import com.example.Keycloak.dto.request.AllergyRequest;
import com.example.Keycloak.dto.response.AllergyResponse;
import com.example.Keycloak.entity.Allergy;
import java.util.List;
import java.util.UUID;

public interface AllergyService {
    AllergyResponse createAllergy(AllergyRequest request);
    AllergyResponse getAllergy(UUID uuid);
    List<AllergyResponse> getAllAllergies();
    AllergyResponse updateAllergy(UUID uuid, AllergyRequest request);
    void deleteAllergy(UUID uuid);
    List<AllergyResponse> getAllergiesByPatientUuid(UUID patientUuid);
} 