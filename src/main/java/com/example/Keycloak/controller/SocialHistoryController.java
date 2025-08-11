package com.example.Keycloak.controller;

import com.example.Keycloak.dto.request.SocialHistoryRequest;
import com.example.Keycloak.dto.response.SocialHistoryResponse;
import com.example.Keycloak.service.SocialHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/social-history")
@RequiredArgsConstructor
public class SocialHistoryController {

    private final SocialHistoryService service;

    @PostMapping("/addSocialHistory")
    public SocialHistoryResponse create(@RequestBody SocialHistoryRequest request) {
        return service.create(request);
    }

    @PutMapping("/update/{uuid}")
    public SocialHistoryResponse update(@PathVariable UUID uuid,
                                        @RequestBody SocialHistoryRequest request) {
        return service.update(uuid, request);
    }

    @DeleteMapping("/delete/{uuid}")
    public void delete(@PathVariable UUID uuid) {
        service.delete(uuid);
    }

    @GetMapping("/by-patient/{patientUuid}")
    public List<SocialHistoryResponse> getByPatientUuid(@PathVariable UUID patientUuid) {
        return service.getByPatientUuid(patientUuid);
    }
}