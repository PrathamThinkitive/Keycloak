package com.example.Keycloak.repository;

import com.example.Keycloak.entity.Provider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProviderRepository extends JpaRepository<Provider, Long> {
    Optional<Provider> findByUuid(UUID uuid);
    void deleteByUuid(UUID uuid);
}
