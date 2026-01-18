package com.skillbox.booking_app.dto;


import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public record EventDto(
        @NotNull Long id,
        @NotBlank String title,
        @NotBlank String description,
        @Valid @NotNull LocationDto location,
        @NotNull LocalDateTime dateEvent,
        @NotNull BigDecimal price,
        @NotNull @Positive int totalTickets,
        @NotNull int availableTickets) {
}
