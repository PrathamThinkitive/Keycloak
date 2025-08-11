package com.example.Keycloak.repository;

import com.example.Keycloak.entity.Allergy;
import com.example.Keycloak.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface AllergyRepository extends JpaRepository<Allergy, Integer> {
    Optional<Allergy> findByUuid(UUID uuid);
    List<Allergy> findAllByPatient(Patient patient);
} 