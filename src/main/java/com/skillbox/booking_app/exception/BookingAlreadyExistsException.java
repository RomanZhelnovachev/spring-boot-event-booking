package com.skillbox.booking_app.exception;

import java.util.UUID;

public class BookingAlreadyExistsException extends RuntimeException {
    public BookingAlreadyExistsException(UUID userId,
                                         UUID eventId) {
        super("User with ID: " + userId + " already has a reservation for event with ID: " + eventId);
    }
}
