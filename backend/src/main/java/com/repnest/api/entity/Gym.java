package com.repnest.api.entity;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "gym")
public class Gym {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    public Gym() {}
    public Gym(String name) {
        this.name = name;
    }
    public UUID getId() {return id;}
    public String getName() {return name;}
    public Instant getCreatedAt() {return createdAt;}
}
