package com.skillbox.booking_app.exception;


public class LocationNotFoundException extends RuntimeException {
    public LocationNotFoundException(Long locationId) {
        super("Location not found with ID: " + locationId);
    }
}
