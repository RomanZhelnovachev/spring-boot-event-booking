package com.skillbox.booking_app.dto;

import com.skillbox.booking_app.entity.BookingStatus;

public record UpdateBookingRequest(BookingStatus status) {
}
