package com.streamly.backend.exceptions;

public class OperationNotAllowedException extends RuntimeException {
    public OperationNotAllowedException(String role, String action) {
        super(String.format("Role '%s' is not allowed to %s", role, action));
    }
}
