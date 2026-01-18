package com.skillbox.booking_app.exception;

public class UncorrectAuthenticationException extends RuntimeException {
    public UncorrectAuthenticationException(String message) {
        super("Uncorrectly  authentication");
    }
}
