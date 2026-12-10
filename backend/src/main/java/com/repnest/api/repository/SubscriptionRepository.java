package com.repnest.api.repository;

import com.repnest.api.entity.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SubscriptionRepository extends JpaRepository<Subscription, UUID> {
//    
    List<Subscription> findByAppUserIdAndStatus(UUID appUserId, String status);
}
