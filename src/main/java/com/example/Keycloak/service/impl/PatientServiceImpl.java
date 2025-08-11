package com.example.Keycloak.service.impl;

import com.example.Keycloak.dto.request.PatientRequest;
import com.example.Keycloak.dto.response.PatientResponse;
import com.example.Keycloak.entity.Patient;
import com.example.Keycloak.entity.UserEntity;
import com.example.Keycloak.repository.PatientRepository;
import com.example.Keycloak.repository.UserRepository;
import com.example.Keycloak.service.EmailService;
import com.example.Keycloak.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final UserRepository userEntityRepository;

    @Autowired
    private EmailService emailService;

    @Override
    public PatientResponse createPatient(PatientRequest request) {
        UserEntity user = UserEntity.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .dob(request.getDob())
                .gender(request.getGender())
                .build();
        userEntityRepository.save(user);

        Patient patient = Patient.builder()
                .userEntity(user)
                .ssn(request.getSsn())
                .accountNo(request.getAccountNo())
                .address(request.getAddress())
                .state(request.getState())
                .city(request.getCity())
                .postalCode(request.getPostalCode())
                .build();
        patientRepository.save(patient);

        String subject = "Welcome to Our Clinic!";
        String body = "Dear " + request.getFirstName() + ",\n\nThank you for registering with us.\n\nRegards,\nClinic Team";
        emailService.sendEmail(request.getEmail(), subject, body);

        return mapToResponse(patient);
    }

    @Override
    public PatientResponse getPatientByUuid(UUID uuid) {
        Patient patient = patientRepository.findByUuid(uuid)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        return mapToResponse(patient);
    }

    @Override
    public List<PatientResponse> getAllPatients() {
        return patientRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PatientResponse updatePatient(UUID uuid, PatientRequest request) {
        Patient patient = patientRepository.findByUuid(uuid)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        UserEntity user = patient.getUserEntity();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setDob(request.getDob());
        user.setGender(request.getGender());
        userEntityRepository.save(user);

        patient.setSsn(request.getSsn());
        patient.setAccountNo(request.getAccountNo());
        patient.setAddress(request.getAddress());
        patient.setState(request.getState());
        patient.setCity(request.getCity());
        patient.setPostalCode(request.getPostalCode());
        patientRepository.save(patient);

        return mapToResponse(patient);
    }

    @Override
    public void deletePatient(UUID uuid) {
        Patient patient = patientRepository.findByUuid(uuid)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        patientRepository.delete(patient);
        userEntityRepository.delete(patient.getUserEntity());
    }

    private PatientResponse mapToResponse(Patient patient) {
        UserEntity user = patient.getUserEntity();
        return PatientResponse.builder()
                .uuid(patient.getUuid())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .dob(user.getDob())
                .gender(user.getGender())
                .ssn(patient.getSsn())
                .accountNo(patient.getAccountNo())
                .address(patient.getAddress())
                .state(patient.getState())
                .city(patient.getCity())
                .postalCode(patient.getPostalCode())
                .build();
    }
}