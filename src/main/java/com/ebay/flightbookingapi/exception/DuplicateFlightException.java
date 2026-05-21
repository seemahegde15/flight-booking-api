package com.ebay.flightbookingapi.exception;

public class DuplicateFlightException extends RuntimeException {

    public DuplicateFlightException(String message) {
        super(message);
    }
}