package com.repnest.api.service;

import com.repnest.api.entity.AppUser;
import com.repnest.api.entity.Role;
import com.repnest.api.repository.AppUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class UserService {
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AppUser registerMember(String fullName, String email, String rawPassword, String phone) {
        String normalizedEmail = email.strip().toLowerCase();
        if(appUserRepository.existsByEmail(normalizedEmail)) {
            throw new IllegalArgumentException("An account with this email already exists.");
        }
        AppUser user = new AppUser();
        user.setFullName(fullName);
        user.setEmail(normalizedEmail);
        user.setPhone(phone != null ? phone.strip() : null);
        user.setRole(Role.MEMBER);
        user.setPasswordHash(passwordEncoder.encode(rawPassword));
        user.setQrToken(UUID.randomUUID().toString());

        return appUserRepository.save(user);
    }
}
