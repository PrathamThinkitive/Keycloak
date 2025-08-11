package com.example.Keycloak.service.impl;

import com.example.Keycloak.dto.request.MedicationRequest;
import com.example.Keycloak.dto.response.MedicationResponse;
import com.example.Keycloak.entity.Medication;
import com.example.Keycloak.entity.Patient;
import com.example.Keycloak.repository.MedicationRepository;
import com.example.Keycloak.repository.PatientRepository;
import com.example.Keycloak.service.MedicationService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MedicationServiceImpl implements MedicationService {

    private final MedicationRepository medicationRepository;
    private final PatientRepository patientRepository;

    @Override
    public MedicationResponse createMedication(MedicationRequest request) {
        Patient patient = patientRepository.findByUuid(request.getPatientUuid())
                .orElseThrow(() -> new EntityNotFoundException("Patient not found"));

        Medication medication = Medication.builder()
                .medicationName(request.getMedicationName())
                .description(request.getDescription())
                .date(request.getDate())
                .patient(patient)
                .build();

        Medication saved = medicationRepository.save(medication);
        return toResponse(saved);
    }

    @Override
    public MedicationResponse updateMedication(UUID uuid, MedicationRequest request) {
        Medication medication = medicationRepository.findByUuid(uuid)
                .orElseThrow(() -> new EntityNotFoundException("Medication not found"));

        medication.setMedicationName(request.getMedicationName());
        medication.setDescription(request.getDescription());
        medication.setDate(request.getDate());

        return toResponse(medicationRepository.save(medication));
    }

    @Override
    public void deleteMedication(UUID uuid) {
        Medication medication = medicationRepository.findByUuid(uuid)
                .orElseThrow(() -> new EntityNotFoundException("Medication not found"));
        medicationRepository.delete(medication);
    }

    @Override
    public List<MedicationResponse> getMedicationsByPatient(UUID patientUuid) {
        return medicationRepository.findByPatientUuid(patientUuid).stream()
                .sorted(Comparator.comparing(Medication::getDate).reversed())
                .map(this::toResponse)
                .toList();
    }

    private MedicationResponse toResponse(Medication medication) {
        return MedicationResponse.builder()
                .uuid(medication.getUuid())
                .medicationName(medication.getMedicationName())
                .description(medication.getDescription())
                .date(medication.getDate())
                .patientUuid(medication.getPatient().getUuid())
                .build();
    }
}