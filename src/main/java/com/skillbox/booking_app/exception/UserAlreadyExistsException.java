package com.skillbox.booking_app.exception;

public class UserAlreadyExistsException extends RuntimeException {
    public UserAlreadyExistsException(String email) {
        super("Email already taken: " + email);
    }
}
