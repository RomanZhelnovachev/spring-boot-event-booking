package com.skillbox.booking_app.dto;

import com.skillbox.booking_app.entity.Booking;
import com.skillbox.booking_app.entity.Location;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record EventDto(UUID id, String name, String description, LocationDto location, LocalDateTime dateEvent, BigDecimal price, int totalSeats, int availableSeats) {
}
