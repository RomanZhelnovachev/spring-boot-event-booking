package com.skillbox.booking_app.dto;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record EventDto(UUID id, String name, String description, LocationDto location, LocalDateTime dateEvent, BigDecimal price, int totalSeats, int availableSeats) {
}
