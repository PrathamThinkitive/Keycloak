package com.example.Keycloak.controller;

import com.example.Keycloak.dto.request.VitalsRequest;
import com.example.Keycloak.dto.response.VitalsResponse;
import com.example.Keycloak.service.VitalsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/vitals")
@RequiredArgsConstructor
public class VitalsController {

    private final VitalsService service;

    @PostMapping("/add")
    public VitalsResponse create(@RequestBody VitalsRequest request) {
        return service.create(request);
    }

    @PutMapping("/update/{uuid}")
    public VitalsResponse update(@PathVariable UUID uuid,
                                 @RequestBody VitalsRequest request) {
        return service.update(uuid, request);
    }

    @DeleteMapping("/delete/{uuid}")
    public void delete(@PathVariable UUID uuid) {
        service.delete(uuid);
    }

    @GetMapping("/by-patient/{patientUuid}")
    public List<VitalsResponse> getByPatientUuid(@PathVariable UUID patientUuid) {
        return service.getByPatientUuid(patientUuid);
    }
}
