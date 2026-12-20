package com.celsooliveira.exception;

/**
 * Signals invalid person data during construction, a name change, or school
 * registration.
 */
public class InvalidPersonException extends RuntimeException {

    /**
     * Creates an exception that identifies the failed validation rule.
     *
     * @param message the reason validation failed
     */
    public InvalidPersonException(String message) {
        super(message);
    }
}
