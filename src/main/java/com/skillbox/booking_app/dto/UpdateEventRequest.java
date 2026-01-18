package com.skillbox.booking_app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public record UpdateEventRequest(
        @NotBlank String title,
        @NotBlank String description,
        @NotNull LocalDateTime dateEvent,
        @NotNull BigDecimal price) {
}
