package com.skillbox.booking_app.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record UpdateEventRequest(String name, String description, LocalDateTime dateEvent, BigDecimal price) {
}
