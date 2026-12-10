package com.repnest.api.repository;

import com.repnest.api.entity.MembershipPlan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MembershipPlanRepository extends JpaRepository<MembershipPlan, UUID> {
//   findByActiveTrue - Hide memberships that are disabled by the admin
    List<MembershipPlan> findByActiveTrue();
}
