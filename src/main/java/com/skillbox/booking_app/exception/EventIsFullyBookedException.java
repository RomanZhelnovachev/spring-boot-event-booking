package com.skillbox.booking_app.exception;

import java.util.UUID;

public class EventIsFullyBookedException extends RuntimeException {
    public EventIsFullyBookedException(UUID eventId) {
        super("Event with ID: " + eventId + " is fully booked");
    }
}
