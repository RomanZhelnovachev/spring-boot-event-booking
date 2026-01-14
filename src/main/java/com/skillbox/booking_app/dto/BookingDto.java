package com.skillbox.booking_app.dto;

import com.skillbox.booking_app.entity.BookingStatus;
import com.skillbox.booking_app.entity.Event;

import java.util.UUID;

public record BookingDto(UUID id, UserSummaryDto user, BookingStatus status, EventDto event) {
}
