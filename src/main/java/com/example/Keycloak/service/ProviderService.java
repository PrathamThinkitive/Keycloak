package com.example.Keycloak.service;

import com.example.Keycloak.dto.request.ProviderRequest;
import com.example.Keycloak.dto.response.ProviderResponse;
import com.example.Keycloak.entity.Provider;

import java.util.List;
import java.util.UUID;

public interface ProviderService {
    ProviderResponse createProvider(ProviderRequest request);
    ProviderResponse getProviderByUuid(UUID uuid);
    List<ProviderResponse> getAllProviders();
    ProviderResponse updateProvider(UUID uuid, ProviderRequest request);
    void deleteProvider(UUID uuid);
}
