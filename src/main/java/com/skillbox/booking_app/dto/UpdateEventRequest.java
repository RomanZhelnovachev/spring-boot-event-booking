package com.skillbox.booking_app.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public record UpdateEventRequest(String title, String description, LocalDateTime dateEvent, BigDecimal price) {
}
