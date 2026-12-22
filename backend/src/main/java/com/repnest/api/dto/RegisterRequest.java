package com.repnest.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "Full name is required")
        String fullName,
        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        String email,
        @NotBlank(message = "Password is required")
        @Size(min = 8, max = 72, message = "Password must be between 8 and 128 characters.")
        @Pattern(regexp = ".*[A-Z].*", message = "Password must include at least one uppercase letter.")
        @Pattern(regexp = ".*[a-z].*", message = "Password must include at least one lowercase letter.")
        @Pattern(regexp = ".*\\d.*", message = "Password must include at least one digit.")
        @Pattern(regexp = ".*[^A-Za-z0-9].*", message = "Password must include at least one special character.")
        @Pattern(regexp = "^(?!.*(.)\\1{2,}).*$", message = "Password cannot contain 3 or more identical characters in a row.")
        String password,
        String phone
) { }
