package com.app.dealer_vehicle.exception;

public class DuplicateResourceException extends RuntimeException{
    public DuplicateResourceException() {
        this("Already Exists!");
    }

    public DuplicateResourceException(String message) {
        super(message);
    }
}
