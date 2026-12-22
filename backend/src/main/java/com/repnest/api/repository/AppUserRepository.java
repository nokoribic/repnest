package com.repnest.api.repository;

import com.repnest.api.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AppUserRepository extends JpaRepository<AppUser, UUID> {
//    Optional - so if we don't find anything there is no error
//    findByEmail - check if account exists with provided email
//    findByQrToken - find user by their QrToken instead of mail or name so access can be done easier in facility
    boolean existsByEmail(String email);
    Optional<AppUser> findByEmail(String email);
    Optional<AppUser> findByQrToken(String qrToken);
}
