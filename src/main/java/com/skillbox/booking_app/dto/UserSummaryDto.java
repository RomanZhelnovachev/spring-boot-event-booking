package com.skillbox.booking_app.dto;

import com.skillbox.booking_app.entity.Role;


public record UserSummaryDto(Long id, String email, Role role) {
}
