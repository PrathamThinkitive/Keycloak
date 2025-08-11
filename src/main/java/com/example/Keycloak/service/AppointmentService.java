package com.example.Keycloak.service;

import com.example.Keycloak.dto.request.AppointmentRequest;
import com.example.Keycloak.dto.response.AppointmentResponse;
import com.example.Keycloak.entity.AppointmentMode;
import com.example.Keycloak.entity.AppointmentStatus;
import com.example.Keycloak.entity.VisitType;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface AppointmentService {
    AppointmentResponse create(AppointmentRequest request);
    AppointmentResponse update(UUID uuid, AppointmentRequest request);
    void delete(UUID uuid);
    List<AppointmentResponse> getAllAppointments(UUID patientUuid, UUID providerUuid, AppointmentStatus status, AppointmentMode mode, VisitType visitType, LocalDate date);
}
