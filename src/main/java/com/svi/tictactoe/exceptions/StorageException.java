package com.svi.tictactoe.exceptions;

/**
 * A record file could not be read or written.
 * StorageExceptionMapper turns it into 500 "The server ran into an unexpected exception."
 */
public class StorageException extends RuntimeException {

    public StorageException(String message, Throwable cause) {
        super(message, cause);
    }

    public StorageException(String message) {
        super(message);
    }
}
