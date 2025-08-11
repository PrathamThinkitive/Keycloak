package com.example.Keycloak.service.impl;

import com.example.Keycloak.dto.request.AllergyRequest;
import com.example.Keycloak.dto.response.AllergyResponse;
import com.example.Keycloak.entity.Allergy;
import com.example.Keycloak.entity.Patient;
import com.example.Keycloak.repository.AllergyRepository;
import com.example.Keycloak.repository.PatientRepository;
import com.example.Keycloak.service.AllergyService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AllergyServiceImpl implements AllergyService {

    private final AllergyRepository allergyRepository;
    private final PatientRepository patientRepository;

    @Override
    public AllergyResponse createAllergy(AllergyRequest request) {
        Patient patient = patientRepository.findByUuid(request.getPatientUuid())
                .orElseThrow(() -> new EntityNotFoundException("Patient not found"));

        Allergy allergy = Allergy.builder()
                .allergyName(request.getAllergyName())
                .allergyCode(request.getAllergyCode())
                .description(request.getDescription())
                .date(request.getDate())
                .patient(patient)
                .build();

        return mapToResponse(allergyRepository.save(allergy));
    }

    @Override
    public AllergyResponse getAllergy(UUID uuid) {
        Allergy allergy = allergyRepository.findByUuid(uuid)
                .orElseThrow(() -> new EntityNotFoundException("Allergy not found"));
        return mapToResponse(allergy);
    }

    @Override
    public List<AllergyResponse> getAllAllergies() {
        return allergyRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AllergyResponse updateAllergy(UUID uuid, AllergyRequest request) {
        Allergy allergy = allergyRepository.findByUuid(uuid)
                .orElseThrow(() -> new EntityNotFoundException("Allergy not found"));

        allergy.setAllergyName(request.getAllergyName());
        allergy.setAllergyCode(request.getAllergyCode());
        allergy.setDescription(request.getDescription());
        allergy.setDate(request.getDate());

        return mapToResponse(allergyRepository.save(allergy));
    }

    @Override
    public void deleteAllergy(UUID uuid) {
        Allergy allergy = allergyRepository.findByUuid(uuid)
                .orElseThrow(() -> new EntityNotFoundException("Allergy not found"));
        allergyRepository.delete(allergy);
    }

    @Override
    public List<AllergyResponse> getAllergiesByPatientUuid(UUID patientUuid) {
        Patient patient = patientRepository.findByUuid(patientUuid)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found"));

        return allergyRepository.findAllByPatient(patient)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private AllergyResponse mapToResponse(Allergy allergy) {
        return AllergyResponse.builder()
                .uuid(allergy.getUuid())
                .allergyName(allergy.getAllergyName())
                .allergyCode(allergy.getAllergyCode())
                .description(allergy.getDescription())
                .date(allergy.getDate())
                .build();
    }
}