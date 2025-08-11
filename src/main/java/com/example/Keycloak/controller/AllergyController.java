package com.example.Keycloak.controller;

import com.example.Keycloak.dto.request.AllergyRequest;
import com.example.Keycloak.dto.response.AllergyResponse;
import com.example.Keycloak.entity.Allergy;
import com.example.Keycloak.service.AllergyService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/allergies")
@RequiredArgsConstructor
public class AllergyController {

    private final AllergyService allergyService;

    @PostMapping("/addAllergy")
    public ResponseEntity<AllergyResponse> create(@RequestBody AllergyRequest request) {
        return ResponseEntity.ok(allergyService.createAllergy(request));
    }

    @GetMapping("/all")
    public ResponseEntity<List<AllergyResponse>> getAll() {
        return ResponseEntity.ok(allergyService.getAllAllergies());
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<AllergyResponse> getOne(@PathVariable UUID uuid) {
        return ResponseEntity.ok(allergyService.getAllergy(uuid));
    }

    @PutMapping("/update/{uuid}")
    public ResponseEntity<AllergyResponse> update(@PathVariable UUID uuid, @RequestBody AllergyRequest request) {
        return ResponseEntity.ok(allergyService.updateAllergy(uuid, request));
    }

    @DeleteMapping("/delete/{uuid}")
    public ResponseEntity<Void> delete(@PathVariable UUID uuid) {
        allergyService.deleteAllergy(uuid);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/patient/{patientUuid}")
    public ResponseEntity<List<AllergyResponse>> getByPatient(@PathVariable UUID patientUuid) {
        return ResponseEntity.ok(allergyService.getAllergiesByPatientUuid(patientUuid));
    }
}