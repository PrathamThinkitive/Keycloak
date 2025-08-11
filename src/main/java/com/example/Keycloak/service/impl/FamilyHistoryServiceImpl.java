package com.example.Keycloak.service.impl;

import com.example.Keycloak.dto.request.FamilyHistoryRequest;
import com.example.Keycloak.dto.response.FamilyHistoryResponse;
import com.example.Keycloak.entity.FamilyHistory;
import com.example.Keycloak.entity.Patient;
import com.example.Keycloak.repository.FamilyHistoryRepository;
import com.example.Keycloak.repository.PatientRepository;
import com.example.Keycloak.service.FamilyHistoryService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FamilyHistoryServiceImpl implements FamilyHistoryService {

    private final FamilyHistoryRepository repository;
    private final PatientRepository patientRepository;

    @Override
    public FamilyHistoryResponse create(FamilyHistoryRequest request) {
        Patient patient = patientRepository.findByUuid(request.getPatientUuid())
                .orElseThrow(() -> new EntityNotFoundException("Patient not found"));

        FamilyHistory entity = FamilyHistory.builder()
                .married(request.isMarried())
                .spouseName(request.getSpouseName())
                .spouseOccupation(request.getSpouseOccupation())
                .hasChildren(request.isHasChildren())
                .sons(request.getSons())
                .daughters(request.getDaughters())
                .previousDivorce(request.isPreviousDivorce())
                .patient(patient)
                .build();

        return toResponse(repository.save(entity));
    }

    @Override
    public FamilyHistoryResponse update(UUID uuid, FamilyHistoryRequest request) {
        FamilyHistory entity = repository.findByUuid(uuid)
                .orElseThrow(() -> new EntityNotFoundException("FamilyHistory not found"));

        entity.setMarried(request.isMarried());
        entity.setSpouseName(request.getSpouseName());
        entity.setSpouseOccupation(request.getSpouseOccupation());
        entity.setHasChildren(request.isHasChildren());
        entity.setSons(request.getSons());
        entity.setDaughters(request.getDaughters());
        entity.setPreviousDivorce(request.isPreviousDivorce());

        return toResponse(repository.save(entity));
    }

    @Override
    public void delete(UUID uuid) {
        FamilyHistory entity = repository.findByUuid(uuid)
                .orElseThrow(() -> new EntityNotFoundException("FamilyHistory not found"));
        repository.delete(entity);
    }

    @Override
    public List<FamilyHistoryResponse> getByPatientUuid(UUID patientUuid) {
        return repository.findByPatientUuid(patientUuid).stream()
                .sorted(Comparator.comparingLong(FamilyHistory::getId).reversed())
                .map(this::toResponse)
                .toList();
    }

    private FamilyHistoryResponse toResponse(FamilyHistory entity) {
        return FamilyHistoryResponse.builder()
                .uuid(entity.getUuid())
                .married(entity.isMarried())
                .spouseName(entity.getSpouseName())
                .spouseOccupation(entity.getSpouseOccupation())
                .hasChildren(entity.isHasChildren())
                .sons(entity.getSons())
                .daughters(entity.getDaughters())
                .previousDivorce(entity.isPreviousDivorce())
                .patientUuid(entity.getPatient().getUuid())
                .build();
    }
}
