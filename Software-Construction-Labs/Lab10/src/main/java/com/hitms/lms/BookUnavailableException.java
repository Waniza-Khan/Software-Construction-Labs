package com.hitms.lms;

/** Thrown when a title has no copies to issue. */
public class BookUnavailableException extends Exception {
    public BookUnavailableException(String message) {
        super(message);
    }
}
