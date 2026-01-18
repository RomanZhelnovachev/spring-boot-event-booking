package com.skillbox.booking_app.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record NotificationDto(
        boolean notifyNewEvents,
        boolean notifyUpcoming,
        @Min(1) @Max(24) int notifyBeforeHours) {
}
