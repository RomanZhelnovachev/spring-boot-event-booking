package com.skillbox.booking_app.dto;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateBookingRequest(
        @NotNull Long eventId,
        @NotNull @Positive int ticketCount) {
}
