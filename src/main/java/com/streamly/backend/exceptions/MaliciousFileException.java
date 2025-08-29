package com.streamly.backend.exceptions;

public class MaliciousFileException extends RuntimeException {
    public MaliciousFileException(String message) {
        super(message);
    }
}