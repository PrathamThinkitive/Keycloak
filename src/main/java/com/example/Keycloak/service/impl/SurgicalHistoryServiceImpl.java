package com.example.Keycloak.service.impl;

import com.example.Keycloak.dto.request.SurgicalHistoryRequest;
import com.example.Keycloak.dto.response.SurgicalHistoryResponse;
import com.example.Keycloak.entity.Patient;
import com.example.Keycloak.entity.SurgicalHistory;
import com.example.Keycloak.repository.PatientRepository;
import com.example.Keycloak.repository.SurgicalHistoryRepository;
import com.example.Keycloak.service.SurgicalHistoryService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SurgicalHistoryServiceImpl implements SurgicalHistoryService {

    private final SurgicalHistoryRepository repository;
    private final PatientRepository patientRepository;

    @Override
    public SurgicalHistoryResponse create(SurgicalHistoryRequest request) {
        Patient patient = patientRepository.findByUuid(request.getPatientUuid())
                .orElseThrow(() -> new EntityNotFoundException("Patient not found"));

        SurgicalHistory entity = SurgicalHistory.builder()
                .surgeryName(request.getSurgeryName())
                .description(request.getDescription())
                .localDate(request.getLocalDate())
                .patient(patient)
                .build();

        return toResponse(repository.save(entity));
    }

    @Override
    public SurgicalHistoryResponse update(UUID uuid, SurgicalHistoryRequest request) {
        SurgicalHistory entity = repository.findByUuid(uuid)
                .orElseThrow(() -> new EntityNotFoundException("SurgicalHistory not found"));

        entity.setSurgeryName(request.getSurgeryName());
        entity.setDescription(request.getDescription());
        entity.setLocalDate(request.getLocalDate());

        return toResponse(repository.save(entity));
    }

    @Override
    public void delete(UUID uuid) {
        SurgicalHistory entity = repository.findByUuid(uuid)
                .orElseThrow(() -> new EntityNotFoundException("SurgicalHistory not found"));
        repository.delete(entity);
    }

    @Override
    public List<SurgicalHistoryResponse> getByPatientUuid(UUID patientUuid) {
        return repository.findByPatientUuid(patientUuid).stream()
                .sorted(Comparator.comparingLong(SurgicalHistory::getId).reversed())
                .map(this::toResponse)
                .toList();
    }

    private SurgicalHistoryResponse toResponse(SurgicalHistory entity) {
        return SurgicalHistoryResponse.builder()
                .uuid(entity.getUuid())
                .surgeryName(entity.getSurgeryName())
                .description(entity.getDescription())
                .localDate(entity.getLocalDate())
                .patientUuid(entity.getPatient().getUuid())
                .build();
    }
}
