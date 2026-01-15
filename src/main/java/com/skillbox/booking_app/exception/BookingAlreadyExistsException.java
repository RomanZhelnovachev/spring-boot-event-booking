package com.skillbox.booking_app.exception;


public class BookingAlreadyExistsException extends RuntimeException {
    public BookingAlreadyExistsException(Long userId,
                                         Long eventId) {
        super("User with ID: " + userId + " already has a reservation for event with ID: " + eventId);
    }
}
