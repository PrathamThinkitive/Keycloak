package com.example.Keycloak.service.impl;

import com.example.Keycloak.dto.request.VitalsRequest;
import com.example.Keycloak.dto.response.VitalsResponse;
import com.example.Keycloak.entity.Patient;
import com.example.Keycloak.entity.Vitals;
import com.example.Keycloak.repository.PatientRepository;
import com.example.Keycloak.repository.VitalsRepository;
import com.example.Keycloak.service.VitalsService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VitalsServiceImpl implements VitalsService {

    private final VitalsRepository repository;
    private final PatientRepository patientRepository;

    @Override
    public VitalsResponse create(VitalsRequest request) {
        Patient patient = patientRepository.findByUuid(request.getPatientUuid())
                .orElseThrow(() -> new EntityNotFoundException("Patient not found"));

        Vitals vitals = Vitals.builder()
                .height(request.getHeight())
                .heightUnitOfMeasure(request.getHeightUnitOfMeasure())
                .weight(request.getWeight())
                .weightUnitOfMeasure(request.getWeightUnitOfMeasure())
                .date(request.getDate())
                .patient(patient)
                .build();

        return toResponse(repository.save(vitals));
    }

    @Override
    public VitalsResponse update(UUID uuid, VitalsRequest request) {
        Vitals vitals = repository.findByUuid(uuid)
                .orElseThrow(() -> new EntityNotFoundException("Vitals not found"));

        vitals.setHeight(request.getHeight());
        vitals.setHeightUnitOfMeasure(request.getHeightUnitOfMeasure());
        vitals.setWeight(request.getWeight());
        vitals.setWeightUnitOfMeasure(request.getWeightUnitOfMeasure());
        vitals.setDate(request.getDate());

        return toResponse(repository.save(vitals));
    }

    @Override
    public void delete(UUID uuid) {
        Vitals vitals = repository.findByUuid(uuid)
                .orElseThrow(() -> new EntityNotFoundException("Vitals not found"));
        repository.delete(vitals);
    }

    @Override
    public List<VitalsResponse> getByPatientUuid(UUID patientUuid) {
        return repository.findByPatientUuid(patientUuid).stream()
                .sorted(Comparator.comparingInt(Vitals::getId).reversed())
                .map(this::toResponse)
                .toList();
    }

    private VitalsResponse toResponse(Vitals vitals) {
        return VitalsResponse.builder()
                .uuid(vitals.getUuid())
                .height(vitals.getHeight())
                .heightUnitOfMeasure(vitals.getHeightUnitOfMeasure())
                .weight(vitals.getWeight())
                .weightUnitOfMeasure(vitals.getWeightUnitOfMeasure())
                .date(vitals.getDate())
                .patientUuid(vitals.getPatient().getUuid())
                .build();
    }
}
