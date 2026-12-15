package com.repnest.api.service;

import com.repnest.api.entity.AppUser;
import com.repnest.api.repository.AppUserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class UserService {
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final AppUserRepository appUserRepository;

    public UserService(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }
    public AppUser registerMember(String fullName, String email, String rawPassword, String phone) {
        email = email.strip().toLowerCase();
        if (appUserRepository.findByEmail(email).isPresent())
            throw new IllegalArgumentException("Email is already registered.");
        AppUser user = new AppUser();
        user.setFullName(fullName);
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(rawPassword));
        user.setPhone(phone);
        user.setQrToken(UUID.randomUUID().toString());
        return appUserRepository.save(user);
    }

}
