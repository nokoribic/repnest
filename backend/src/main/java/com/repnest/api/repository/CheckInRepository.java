package com.repnest.api.repository;

import com.repnest.api.entity.CheckIn;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CheckInRepository extends JpaRepository<CheckIn, UUID> {
}
