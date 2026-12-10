package com.repnest.api.service;

import com.repnest.api.entity.AppUser;
import com.repnest.api.repository.AppUserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final AppUserRepository appUserRepository;

    public UserService(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    public AppUser registerMember(String fullName, String email, String rawPassword, String phone) {
        if (appUserRepository.findByEmail(email).isPresent())
            throw new IllegalArgumentException("Email is already registered.");
        AppUser user = new AppUser();
        user.setFullName(fullName);
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(rawPassword));
        user.setPhone(phone);
        return appUserRepository.save(user);
    }

}
