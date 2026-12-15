package com.svi.tictactoe.exceptions;

/**
 * The move breaks a game rule (cell taken, wrong turn, game finished...).
 * InvalidMoveExceptionMapper turns it into 400 "Record could not be saved."
 */
public class InvalidMoveException extends RuntimeException {

    public InvalidMoveException(String message) {
        super(message);
    }
}
