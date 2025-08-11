package com.example.Keycloak.service.impl;

import com.example.Keycloak.dto.request.SocialHistoryRequest;
import com.example.Keycloak.dto.response.SocialHistoryResponse;
import com.example.Keycloak.entity.Patient;
import com.example.Keycloak.entity.SocialHistory;
import com.example.Keycloak.repository.PatientRepository;
import com.example.Keycloak.repository.SocialHistoryRepository;
import com.example.Keycloak.service.SocialHistoryService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SocialHistoryServiceImpl implements SocialHistoryService {

    private final SocialHistoryRepository repository;
    private final PatientRepository patientRepository;

    @Override
    public SocialHistoryResponse create(SocialHistoryRequest request) {
        Patient patient = patientRepository.findByUuid(request.getPatientUuid())
                .orElseThrow(() -> new EntityNotFoundException("Patient not found"));

        SocialHistory entity = SocialHistory.builder()
                .occupation(request.getOccupation())
                .education(request.getEducation())
                .disabled(request.getDisabled())
                .placeOfEmployment(request.getPlaceOfEmployment())
                .patient(patient)
                .build();

        return toResponse(repository.save(entity));
    }

    @Override
    public SocialHistoryResponse update(UUID uuid, SocialHistoryRequest request) {
        SocialHistory entity = repository.findByUuid(uuid)
                .orElseThrow(() -> new EntityNotFoundException("SocialHistory not found"));

        entity.setOccupation(request.getOccupation());
        entity.setEducation(request.getEducation());
        entity.setDisabled(request.getDisabled());
        entity.setPlaceOfEmployment(request.getPlaceOfEmployment());

        return toResponse(repository.save(entity));
    }

    @Override
    public void delete(UUID uuid) {
        SocialHistory entity = repository.findByUuid(uuid)
                .orElseThrow(() -> new EntityNotFoundException("SocialHistory not found"));
        repository.delete(entity);
    }

    @Override
    public List<SocialHistoryResponse> getByPatientUuid(UUID patientUuid) {
        return repository.findByPatientUuid(patientUuid).stream()
                .sorted(Comparator.comparingLong(SocialHistory::getId).reversed())
                .map(this::toResponse)
                .toList();
    }

    private SocialHistoryResponse toResponse(SocialHistory entity) {
        return SocialHistoryResponse.builder()
                .uuid(entity.getUuid())
                .occupation(entity.getOccupation())
                .education(entity.getEducation())
                .disabled(entity.getDisabled())
                .placeOfEmployment(entity.getPlaceOfEmployment())
                .patientUuid(entity.getPatient().getUuid())
                .build();
    }
}
