package com.example.Keycloak.dto.request;

import com.example.Keycloak.entity.AppointmentMode;
import com.example.Keycloak.entity.AppointmentStatus;
import com.example.Keycloak.entity.VisitType;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Data
public class AppointmentRequest {
    private AppointmentStatus appointmentStatus;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private AppointmentMode appointmentMode;
    private VisitType visitType;
    private UUID providerUuid;
    private UUID patientUuid;
}
