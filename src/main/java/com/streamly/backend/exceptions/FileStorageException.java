package com.streamly.backend.exceptions;

import java.io.IOException;
import java.nio.file.InvalidPathException;

public class FileStorageException extends RuntimeException {
    public FileStorageException(String message) {
        super(message);
    }
    public FileStorageException(String message, Throwable cause) {
        super(message, cause);
    }
}
