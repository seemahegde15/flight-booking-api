package com.ebay.flightbookingapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(FlightNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleFlightNotFound(
            FlightNotFoundException ex) {

        return Map.of(
                "error", ex.getMessage()
        );
    }

    @ExceptionHandler(DuplicateFlightException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, String> handleDuplicateFlight(
            DuplicateFlightException ex) {

        return Map.of(
                "error", ex.getMessage()
        );
    }

    @ExceptionHandler(NoSeatsAvailableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleNoSeats(
            NoSeatsAvailableException ex) {

        return Map.of(
                "error", ex.getMessage()
        );
    }
}