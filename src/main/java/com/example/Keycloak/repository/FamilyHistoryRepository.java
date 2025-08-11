package com.example.Keycloak.repository;

import com.example.Keycloak.entity.FamilyHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface FamilyHistoryRepository extends JpaRepository<FamilyHistory, Long> {
    Optional<FamilyHistory> findByUuid(UUID uuid);
    List<FamilyHistory> findByPatientUuid(UUID patientUuid);
}
