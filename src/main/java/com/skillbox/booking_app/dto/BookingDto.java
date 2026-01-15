package com.skillbox.booking_app.dto;


public record BookingDto(Long id, UserSummaryDto user, boolean confirmed, EventDto event) {
}
