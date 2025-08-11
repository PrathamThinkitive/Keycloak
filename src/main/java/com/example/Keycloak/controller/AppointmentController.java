package com.example.Keycloak.controller;

import com.example.Keycloak.dto.request.AppointmentRequest;
import com.example.Keycloak.dto.response.AppointmentResponse;
import com.example.Keycloak.entity.AppointmentMode;
import com.example.Keycloak.entity.AppointmentStatus;
import com.example.Keycloak.entity.VisitType;
import com.example.Keycloak.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService service;

    @PostMapping("/add")
    public AppointmentResponse create(@RequestBody AppointmentRequest request) {
        return service.create(request);
    }

    @PutMapping("/update/{uuid}")
    public AppointmentResponse update(@PathVariable UUID uuid, @RequestBody AppointmentRequest request) {
        return service.update(uuid, request);
    }

    @DeleteMapping("/delete/{uuid}")
    public void delete(@PathVariable UUID uuid) {
        service.delete(uuid);
    }

    @GetMapping("/all")
    public List<AppointmentResponse> getAppointments(
            @RequestParam(required = false) UUID patientUuid,
            @RequestParam(required = false) UUID providerUuid,
            @RequestParam(required = false) AppointmentStatus appointmentStatus,
            @RequestParam(required = false) AppointmentMode appointmentMode,
            @RequestParam(required = false) VisitType visitType,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        return service.getAllAppointments(patientUuid, providerUuid, appointmentStatus, appointmentMode, visitType, date);
    }
}
