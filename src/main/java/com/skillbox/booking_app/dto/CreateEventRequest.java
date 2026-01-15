package com.skillbox.booking_app.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public record CreateEventRequest(String title, String description, Long locationId, LocalDateTime dateEvent, BigDecimal price, int totalTickets) {
}
