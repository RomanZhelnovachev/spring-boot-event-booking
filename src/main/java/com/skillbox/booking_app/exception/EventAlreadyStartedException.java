package com.skillbox.booking_app.exception;

import java.util.UUID;

public class EventAlreadyStartedException extends RuntimeException {
    public EventAlreadyStartedException(UUID eventId) {
        super("Event with ID: " + eventId + " already started");
    }
}
