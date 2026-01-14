package com.skillbox.booking_app.dto;

import com.skillbox.booking_app.entity.Role;

import java.util.List;
import java.util.UUID;

public record UserInfoDto(UUID id, String email, Role role, List<BookingDto> bookings, NotificationDto notification) {
}
