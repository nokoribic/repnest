package com.repnest.api.repository;

import com.repnest.api.entity.Announcement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AnnouncementRepository extends JpaRepository<Announcement, UUID> {
//    So we can have the latest show at the top
    List<Announcement> findAllByOrderByCreatedAtDesc();
}
