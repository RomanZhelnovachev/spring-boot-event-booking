package com.skillbox.booking_app.dto;

import com.skillbox.booking_app.entity.Role;

import java.util.List;


public record UserInfoDto(Long id, String email, Role role, Long chatId, List<BookingDto> bookings, NotificationDto notification) {
}
