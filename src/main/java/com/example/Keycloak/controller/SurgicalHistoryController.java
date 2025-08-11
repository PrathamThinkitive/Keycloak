package com.example.Keycloak.controller;

import com.example.Keycloak.dto.request.SurgicalHistoryRequest;
import com.example.Keycloak.dto.response.SurgicalHistoryResponse;
import com.example.Keycloak.service.SurgicalHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/surgical-history")
@RequiredArgsConstructor
public class SurgicalHistoryController {

    private final SurgicalHistoryService service;

    @PostMapping("/add")
    public SurgicalHistoryResponse create(@RequestBody SurgicalHistoryRequest request) {
        return service.create(request);
    }

    @PutMapping("/update/{uuid}")
    public SurgicalHistoryResponse update(@PathVariable UUID uuid,
                                          @RequestBody SurgicalHistoryRequest request) {
        return service.update(uuid, request);
    }

    @DeleteMapping("/delete/{uuid}")
    public void delete(@PathVariable UUID uuid) {
        service.delete(uuid);
    }

    @GetMapping("/by-patient/{patientUuid}")
    public List<SurgicalHistoryResponse> getByPatientUuid(@PathVariable UUID patientUuid) {
        return service.getByPatientUuid(patientUuid);
    }
}
