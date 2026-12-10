package com.repnest.api.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table (name = "membership_plan")
public class MembershipPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    private String description;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    private int durationDays = 31;

    //Nullable, no value - 24/7
    private LocalTime allowedFrom;
    private LocalTime allowedUntil;

    @Column(nullable = false)
    private boolean active = true;

    public MembershipPlan() {

    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getdurationDays() {
        return durationDays;
    }

    public void setdurationDays(int durationDays) {
        this.durationDays = durationDays;
    }

    public LocalTime getallowedFrom() {
        return allowedFrom;
    }

    public void setallowedFrom(LocalTime allowedFrom) {
        this.allowedFrom = allowedFrom;
    }

    public LocalTime getallowedUntil() {
        return allowedUntil;
    }

    public void setallowedUntil(LocalTime allowedUntil) {
        this.allowedUntil = allowedUntil;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
