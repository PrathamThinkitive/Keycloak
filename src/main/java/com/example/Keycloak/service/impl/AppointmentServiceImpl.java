package com.example.Keycloak.service.impl;

import com.example.Keycloak.dto.request.AppointmentRequest;
import com.example.Keycloak.dto.response.AppointmentResponse;
import com.example.Keycloak.entity.*;
import com.example.Keycloak.repository.AppointmentRepository;
import com.example.Keycloak.repository.PatientRepository;
import com.example.Keycloak.repository.ProviderRepository;
import com.example.Keycloak.service.AppointmentService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository repository;
    private final PatientRepository patientRepository;
    private final ProviderRepository providerRepository;

    @Override
    public AppointmentResponse create(AppointmentRequest request) {
        Patient patient = patientRepository.findByUuid(request.getPatientUuid())
                .orElseThrow(() -> new EntityNotFoundException("Patient not found"));
        Provider provider = providerRepository.findByUuid(request.getProviderUuid())
                .orElseThrow(() -> new EntityNotFoundException("Provider not found"));

        Appointment appointment = Appointment.builder()
                .appointmentStatus(request.getAppointmentStatus())
                .appointmentMode(request.getAppointmentMode())
                .visitType(request.getVisitType())
                .date(request.getDate())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .patient(patient)
                .provider(provider)
                .build();

        return toResponse(repository.save(appointment));
    }

    @Override
    public AppointmentResponse update(UUID uuid, AppointmentRequest request) {
        Appointment appointment = repository.findByUuid(uuid)
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found"));

        appointment.setAppointmentStatus(request.getAppointmentStatus());
        appointment.setAppointmentMode(request.getAppointmentMode());
        appointment.setVisitType(request.getVisitType());
        appointment.setDate(request.getDate());
        appointment.setStartTime(request.getStartTime());
        appointment.setEndTime(request.getEndTime());

        return toResponse(repository.save(appointment));
    }

    @Override
    public void delete(UUID uuid) {
        Appointment appointment = repository.findByUuid(uuid)
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found"));
        repository.delete(appointment);
    }

    @Override
    public List<AppointmentResponse> getAllAppointments(UUID patientUuid, UUID providerUuid,
                                                        AppointmentStatus status,
                                                        AppointmentMode mode,
                                                        VisitType visitType,
                                                        LocalDate date) {
        return repository.findAll().stream()
                .filter(a -> patientUuid == null || a.getPatient().getUuid().equals(patientUuid))
                .filter(a -> providerUuid == null || a.getProvider().getUuid().equals(providerUuid))
                .filter(a -> status == null || a.getAppointmentStatus() == status)
                .filter(a -> mode == null || a.getAppointmentMode() == mode)
                .filter(a -> visitType == null || a.getVisitType() == visitType)
                .filter(a -> date == null || a.getDate().equals(date))
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private AppointmentResponse toResponse(Appointment appointment) {
        return AppointmentResponse.builder()
                .uuid(appointment.getUuid())
                .appointmentStatus(appointment.getAppointmentStatus())
                .appointmentMode(appointment.getAppointmentMode())
                .visitType(appointment.getVisitType())
                .date(appointment.getDate())
                .startTime(appointment.getStartTime())
                .endTime(appointment.getEndTime())
                .patientUuid(appointment.getPatient().getUuid())
                .providerUuid(appointment.getProvider().getUuid())
                .build();
    }
}
