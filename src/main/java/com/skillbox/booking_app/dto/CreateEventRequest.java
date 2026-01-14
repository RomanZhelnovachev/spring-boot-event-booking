package com.skillbox.booking_app.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record CreateEventRequest(String name, String description, UUID locationId, LocalDateTime dateEvent, BigDecimal price, int totalSeats) {
}
