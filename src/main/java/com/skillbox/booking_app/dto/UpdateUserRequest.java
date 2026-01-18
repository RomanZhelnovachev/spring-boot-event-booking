package com.skillbox.booking_app.dto;

import com.skillbox.booking_app.entity.NotificationStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public record UpdateUserRequest(
        @NotNull @Email String email,
        @Valid @NotNull NotificationStatus notificationStatus) {
}
