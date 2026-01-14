package com.skillbox.booking_app.dto;

import com.skillbox.booking_app.entity.BookingStatus;

import java.util.UUID;

public record BookingDto(UUID id, UserSummaryDto user, BookingStatus status, EventDto event) {
}
