package com.skillbox.booking_app.dto;


import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record BookingDto(
        @NotNull Long id,
        @Valid @NotNull UserSummaryDto user,
        boolean confirmed,
        @Valid @NotNull EventDto event) {
}
