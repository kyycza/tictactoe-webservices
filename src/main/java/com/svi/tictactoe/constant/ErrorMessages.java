package com.svi.tictactoe.constant;

/**
 * Details that explain why a request failed.
 */
public final class ErrorMessages {

    private ErrorMessages() {
    }

    /* Request body checks */
    public static final String BODY_REQUIRED = "The request body is required.";
    public static final String GAMEID_REQUIRED = "gameid is required.";
    public static final String GAMEID_INVALID = "gameid must be a UUID.";
    public static final String PLAYERID_REQUIRED = "playerid is required.";
    public static final String PLAYERID_INVALID = "playerid must be a UUID.";
    public static final String PLAYERNAME_REQUIRED = "playerName is required.";
    public static final String PLAYERNAME_INVALID = "playerName cannot contain commas or line breaks.";
    public static final String PLAYERNAME_TOO_LONG = "playerName can have at most 50 characters.";
    public static final String SYMBOL_REQUIRED = "symbol is required.";
    public static final String SYMBOL_INVALID = "symbol must be X or O.";
    public static final String LOCATION_REQUIRED = "location is required.";
    public static final String LOCATION_INVALID = "location must be a number from 0 to 8.";
    public static final String DATESAVE_REQUIRED = "datesave is required.";
    public static final String DATESAVE_INVALID = "datesave must use the format yyyy-MM-dd HH:mm:ss.";
}