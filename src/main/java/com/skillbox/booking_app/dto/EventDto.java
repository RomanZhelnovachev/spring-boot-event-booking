package com.skillbox.booking_app.dto;


import java.math.BigDecimal;
import java.time.LocalDateTime;


public record EventDto(Long id, String title, String description, LocationDto location, LocalDateTime dateEvent, BigDecimal price, int totalTickets, int availableTickets) {
}
