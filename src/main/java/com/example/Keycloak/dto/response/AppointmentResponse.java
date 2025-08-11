package com.example.Keycloak.dto.response;

import com.example.Keycloak.entity.AppointmentMode;
import com.example.Keycloak.entity.AppointmentStatus;
import com.example.Keycloak.entity.VisitType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Data
@Builder
public class AppointmentResponse {
    private UUID uuid;
    private AppointmentStatus appointmentStatus;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private AppointmentMode appointmentMode;
    private VisitType visitType;
    private UUID patientUuid;
    private UUID providerUuid;
}
