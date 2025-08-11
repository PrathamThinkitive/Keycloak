package com.example.Keycloak.controller;

import com.example.Keycloak.dto.request.ProviderRequest;
import com.example.Keycloak.dto.response.ProviderResponse;
import com.example.Keycloak.entity.Provider;
import com.example.Keycloak.service.ProviderService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/providers")
@RequiredArgsConstructor
public class ProviderController {

    private final ProviderService providerService;

    @PostMapping("/addProvider")
    public ResponseEntity<ProviderResponse> createProvider(@RequestBody ProviderRequest request) {
        return ResponseEntity.ok(providerService.createProvider(request));
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<ProviderResponse> getProvider(@PathVariable UUID uuid) {
        return ResponseEntity.ok(providerService.getProviderByUuid(uuid));
    }

    @GetMapping("/all")
    public ResponseEntity<List<ProviderResponse>> getAllProviders() {
        return ResponseEntity.ok(providerService.getAllProviders());
    }

    @PutMapping("/update/{uuid}")
    public ResponseEntity<ProviderResponse> updateProvider(
            @PathVariable UUID uuid,
            @RequestBody ProviderRequest request) {
        return ResponseEntity.ok(providerService.updateProvider(uuid, request));
    }

    @DeleteMapping("/delete/{uuid}")
    public ResponseEntity<Void> deleteProvider(@PathVariable UUID uuid) {
        providerService.deleteProvider(uuid);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/sign-in")
    public ResponseEntity<String> providerSign() {
        return ResponseEntity.ok("Provider signed in successfully");
    }
}