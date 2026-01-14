package com.skillbox.booking_app.exception;

import java.util.UUID;

public class LocationNotFoundException extends RuntimeException {
    public LocationNotFoundException(UUID locationId) {
        super("Location not found with ID: " + locationId);
    }
}
