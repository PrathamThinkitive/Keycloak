package com.example.Keycloak.service.impl;

import com.example.Keycloak.dto.request.ProviderRequest;
import com.example.Keycloak.dto.response.ProviderResponse;
import com.example.Keycloak.entity.Provider;
import com.example.Keycloak.entity.UserEntity;
import com.example.Keycloak.repository.ProviderRepository;
import com.example.Keycloak.repository.UserRepository;
import com.example.Keycloak.service.ProviderService;
import com.example.Keycloak.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProviderServiceImpl implements ProviderService {

    private final ProviderRepository providerRepository;
    private final UserRepository userRepository;

    @Autowired
    private UserService userService;

    @Override
    public ProviderResponse createProvider(ProviderRequest request) {
        UserEntity user = UserEntity.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .dob(request.getDob())
                .gender(request.getGender())
                .password(request.getPassWord())
                .userName(request.getUserName())
                .build();
        userService.addUser(user);

        Provider provider = Provider.builder()
                .userEntity(user)
                .npi(request.getNpi())
                .spi(request.getSpi())
                .addressLine1(request.getAddressLine1())
                .addressLine2(request.getAddressLine2())
                .state(request.getState())
                .city(request.getCity())
                .postalCode(request.getPostalCode())
                .build();

        providerRepository.save(provider);
        return mapToResponse(provider);
    }

    @Override
    public ProviderResponse getProviderByUuid(UUID uuid) {
        Provider provider = providerRepository.findByUuid(uuid)
                .orElseThrow(() -> new RuntimeException("Provider not found"));
        return mapToResponse(provider);
    }

    @Override
    public List<ProviderResponse> getAllProviders() {
        return providerRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ProviderResponse updateProvider(UUID uuid, ProviderRequest request) {
        Provider provider = providerRepository.findByUuid(uuid)
                .orElseThrow(() -> new RuntimeException("Provider not found"));

        UserEntity user = provider.getUserEntity();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setDob(request.getDob());
        user.setGender(request.getGender());
        userRepository.save(user);

        provider.setNpi(request.getNpi());
        provider.setSpi(request.getSpi());
        provider.setAddressLine1(request.getAddressLine1());
        provider.setAddressLine2(request.getAddressLine2());
        provider.setState(request.getState());
        provider.setCity(request.getCity());
        provider.setPostalCode(request.getPostalCode());
        providerRepository.save(provider);

        return mapToResponse(provider);
    }

    @Override
    public void deleteProvider(UUID uuid) {
        Provider provider = providerRepository.findByUuid(uuid)
                .orElseThrow(() -> new RuntimeException("Provider not found"));
        providerRepository.delete(provider);
        userRepository.delete(provider.getUserEntity());
    }

    private ProviderResponse mapToResponse(Provider provider) {
        UserEntity user = provider.getUserEntity();
        return ProviderResponse.builder()
                .uuid(provider.getUuid())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .dob(user.getDob())
                .gender(user.getGender())
                .npi(provider.getNpi())
                .spi(provider.getSpi())
                .addressLine1(provider.getAddressLine1())
                .addressLine2(provider.getAddressLine2())
                .state(provider.getState())
                .city(provider.getCity())
                .postalCode(provider.getPostalCode())
                .userName(user.getUserName())
                .build();
    }
}