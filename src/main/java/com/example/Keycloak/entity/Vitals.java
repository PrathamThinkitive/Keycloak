package com.example.Keycloak.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Entity
@Table(name = "vitals")
public class Vitals {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Builder.Default
    private UUID uuid = UUID.randomUUID();

    private String height;

    private String heightUnitOfMeasure;

    private String weight;

    private String weightUnitOfMeasure;

    private LocalDate date;

    @ManyToOne(fetch = FetchType.LAZY)
    private Patient patient;
}
