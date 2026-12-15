package com.repnest.api.dto;

import com.repnest.api.entity.AppUser;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String fullName,
        String email,
        String phone,
        String qrToken,
        boolean active
) {
    public static UserResponse from(AppUser user) {
        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getPhone(),
                user.getQrToken(),
                user.isActive()
        );
    }
}
