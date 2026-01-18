package com.skillbox.booking_app.dto;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record UpdateNotificationRequest
        (boolean notifyNewEvents,
         boolean notifyUpcoming,
         @Min(1) @Max(24) int notifyBeforeHours) {
}
