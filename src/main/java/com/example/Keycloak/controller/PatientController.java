package com.example.Keycloak.controller;

import com.example.Keycloak.dto.request.PatientRequest;
import com.example.Keycloak.dto.response.PatientResponse;
import com.example.Keycloak.entity.Patient;
import com.example.Keycloak.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @PostMapping("/addPatient")
    public ResponseEntity<PatientResponse> createPatient(@RequestBody PatientRequest request) {
        return ResponseEntity.ok(patientService.createPatient(request));
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<PatientResponse> getPatient(@PathVariable UUID uuid) {
        return ResponseEntity.ok(patientService.getPatientByUuid(uuid));
    }

    @GetMapping("/all")
    public ResponseEntity<List<PatientResponse>> getAllPatients() {
        return ResponseEntity.ok(patientService.getAllPatients());
    }

    @PutMapping("/update/{uuid}")
    public ResponseEntity<PatientResponse> updatePatient(@PathVariable UUID uuid, @RequestBody PatientRequest request) {
        return ResponseEntity.ok(patientService.updatePatient(uuid, request));
    }

    @DeleteMapping("/delete/{uuid}")
    public ResponseEntity<Void> deletePatient(@PathVariable UUID uuid) {
        patientService.deletePatient(uuid);
        return ResponseEntity.noContent().build();
    }
}