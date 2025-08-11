package com.example.Keycloak.repository;

import com.example.Keycloak.entity.SurgicalHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface SurgicalHistoryRepository extends JpaRepository<SurgicalHistory, Long> {
    Optional<SurgicalHistory> findByUuid(UUID uuid);
    List<SurgicalHistory> findByPatientUuid(UUID patientUuid);
}
