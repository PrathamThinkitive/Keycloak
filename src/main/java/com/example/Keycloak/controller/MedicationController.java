package com.example.Keycloak.controller;

import com.example.Keycloak.dto.request.MedicationRequest;
import com.example.Keycloak.dto.response.MedicationResponse;
import com.example.Keycloak.entity.Medication;
import com.example.Keycloak.service.MedicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/medications")
@RequiredArgsConstructor
public class MedicationController {

    private final MedicationService medicationService;

    @PostMapping("/add")
    public ResponseEntity<MedicationResponse> addMedication(@RequestBody MedicationRequest request) {
        return ResponseEntity.ok(medicationService.createMedication(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicationResponse> updateMedication(@PathVariable UUID uuid, @RequestBody MedicationRequest request) {
        return ResponseEntity.ok(medicationService.updateMedication(uuid, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedication(@PathVariable UUID uuid) {
        medicationService.deleteMedication(uuid);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/patient/{uuid}")
    public ResponseEntity<List<MedicationResponse>> getMedicationsByPatientId(@PathVariable UUID uuid) {
        return ResponseEntity.ok(medicationService.getMedicationsByPatient(uuid));
    }
}
