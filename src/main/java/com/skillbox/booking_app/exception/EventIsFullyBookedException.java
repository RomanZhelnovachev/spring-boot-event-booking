package com.skillbox.booking_app.exception;


public class EventIsFullyBookedException extends RuntimeException {
    public EventIsFullyBookedException(Long eventId) {
        super("Event with ID: " + eventId + " is fully booked");
    }
}
