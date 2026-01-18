package com.skillbox.booking_app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public record CreateEventRequest(
        @NotBlank String title,
        @NotBlank String description,
        @NotNull Long locationId,
        @NotNull LocalDateTime dateEvent,
        @NotNull BigDecimal price,
        @NotNull @Positive int totalTickets) {
}
