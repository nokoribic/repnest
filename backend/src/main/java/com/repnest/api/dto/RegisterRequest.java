package com.repnest.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "Full name is required")
        String fullName,
        @NotBlank(message = "E-mail is required")
        @Email(message = "Enter a valid e-mail")
        String email,
        @NotBlank(message = "Password is required")
        @Size(min = 8)
        @Pattern(
                regexp = "^(?!.*(.)\1\1)(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z0-9]).{8,64}$",
                message = "Password must be 8-64 characters and include lowercase, uppercase, a digit, and a special character."
        )
        String password,
        String phone
) {

}
