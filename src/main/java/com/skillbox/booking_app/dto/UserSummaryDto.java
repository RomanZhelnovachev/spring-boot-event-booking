package com.skillbox.booking_app.dto;

import com.skillbox.booking_app.entity.Role;

import java.util.UUID;

public record UserSummaryDto(UUID id, String email, Role role) {
}
