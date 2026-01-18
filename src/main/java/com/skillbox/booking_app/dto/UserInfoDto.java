package com.skillbox.booking_app.dto;

import com.skillbox.booking_app.entity.Role;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;


public record UserInfoDto(
        @NotNull Long id,
        @NotBlank @Email String email,
        @Valid @NotNull Role role,
        Long chatId,
        List<BookingDto> bookings,
        @Valid @NotNull NotificationDto notification) {
}
