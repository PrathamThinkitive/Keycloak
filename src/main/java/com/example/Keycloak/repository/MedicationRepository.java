package com.example.Keycloak.repository;

import com.example.Keycloak.entity.Medication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MedicationRepository extends JpaRepository<Medication, Long> {

    Optional<Medication> findByUuid(UUID uuid);
    List<Medication> findByPatientUuid(UUID uuid);
}
