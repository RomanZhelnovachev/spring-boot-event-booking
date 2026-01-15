package com.skillbox.booking_app.exception;


public class EventAlreadyStartedException extends RuntimeException {
    public EventAlreadyStartedException(Long eventId) {
        super("Event with ID: " + eventId + " already started");
    }
}
