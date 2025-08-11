package com.example.Keycloak.repository;

import com.example.Keycloak.entity.Vitals;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface VitalsRepository extends JpaRepository<Vitals, Integer> {
    Optional<Vitals> findByUuid(UUID uuid);
    List<Vitals> findByPatientUuid(UUID patientUuid);
}
