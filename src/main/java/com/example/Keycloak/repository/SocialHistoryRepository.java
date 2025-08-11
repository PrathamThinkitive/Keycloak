package com.example.Keycloak.repository;

import com.example.Keycloak.entity.SocialHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface SocialHistoryRepository extends JpaRepository<SocialHistory, Long> {
    Optional<SocialHistory> findByUuid(UUID uuid);
    List<SocialHistory> findByPatientUuid(UUID patientUuid);
}
