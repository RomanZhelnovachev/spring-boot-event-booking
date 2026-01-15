package com.skillbox.booking_app.config;


public record Config(String jwtSecret) {
    public Config {
        if (jwtSecret == null || jwtSecret.isEmpty()) {
            throw new IllegalArgumentException("The secret key is not set");
        }
    }
}
