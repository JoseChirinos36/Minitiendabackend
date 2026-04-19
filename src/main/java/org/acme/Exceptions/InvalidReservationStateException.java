package org.acme.Exceptions;

public class InvalidReservationStateException  extends RuntimeException {
    public InvalidReservationStateException(String message) {
        super(message);
    }
}