package com.svi.tictactoe.exceptions;

/**
 * The <gameid>.txt or <playerid>.txt file does not exist.
 * RecordNotFoundExceptionMapper turns it into 404 "Record not found."
 */
public class RecordNotFoundException extends RuntimeException {

    public RecordNotFoundException(String message) {
        super(message);
    }
}
