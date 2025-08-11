package com.example.Keycloak.controller;

import com.example.Keycloak.dto.request.FamilyHistoryRequest;
import com.example.Keycloak.dto.response.FamilyHistoryResponse;
import com.example.Keycloak.service.FamilyHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/family-history")
@RequiredArgsConstructor
public class FamilyHistoryController {

    private final FamilyHistoryService service;

    @PostMapping("/add")
    public FamilyHistoryResponse create(@RequestBody FamilyHistoryRequest request) {
        return service.create(request);
    }

    @PutMapping("/update/{uuid}")
    public FamilyHistoryResponse update(@PathVariable UUID uuid,
                                        @RequestBody FamilyHistoryRequest request) {
        return service.update(uuid, request);
    }

    @DeleteMapping("/delete/{uuid}")
    public void delete(@PathVariable UUID uuid) {
        service.delete(uuid);
    }

    @GetMapping("/by-patient/{patientUuid}")
    public List<FamilyHistoryResponse> getByPatientUuid(@PathVariable UUID patientUuid) {
        return service.getByPatientUuid(patientUuid);
    }
}
