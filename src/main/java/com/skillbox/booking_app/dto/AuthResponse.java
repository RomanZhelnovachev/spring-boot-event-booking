package com.skillbox.booking_app.dto;

import jakarta.validation.constraints.NotBlank;

public record AuthResponse(
        @NotBlank String token,
        @NotBlank String role) {
}
