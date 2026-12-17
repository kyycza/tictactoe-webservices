package com.svi.constant;

/**
 * Details that explain why a request failed.
 */
public final class ErrorMessages {

    private ErrorMessages() {
    }

    public static final String BODY_REQUIRED = "The request body is required.";
    public static final String BODY_INVALID = "The request body is not valid JSON or a field has the wrong type.";
    public static final String GAMEID_REQUIRED = "gameid is required.";
    public static final String GAMEID_INVALID = "gameid must be a UUID.";
    public static final String PLAYERID_REQUIRED = "playerid is required.";
    public static final String PLAYERID_INVALID = "playerid must be a UUID.";
    public static final String PLAYERNAME_REQUIRED = "playerName is required.";
    public static final String PLAYERNAME_INVALID = "playerName cannot contain commas or line breaks.";
    public static final String PLAYERNAME_TOO_LONG = "playerName can have at most 12 characters.";
    public static final String SYMBOL_REQUIRED = "symbol is required.";
    public static final String SYMBOL_INVALID = "symbol must be X or O.";
    public static final String LOCATION_REQUIRED = "location is required.";
    public static final String LOCATION_INVALID = "location must be a number from 0 to 8.";
    public static final String DATESAVE_REQUIRED = "datesave is required.";
    public static final String DATESAVE_INVALID = "datesave must use the format yyyy-MM-dd HH:mm:ss.";

    public static final String LOCATION_TAKEN = "Location %d is already taken in game %s.";
    public static final String GAME_FINISHED = "Game %s is already finished.";
    public static final String NOT_YOUR_TURN = "It is not %s's turn. The last move was also %s.";
    public static final String PLAYER_HAS_OTHER_SYMBOL = "Player %s already plays %s in game %s.";
    public static final String SYMBOL_TAKEN = "Symbol %s already belongs to another player in game %s.";

    public static final String PLAYER_NOT_FOUND = "Player with id = %s is not found.";
    public static final String GAME_NOT_FOUND = "Game with id = %s is not found.";
    public static final String NO_GAMES = "There are no saved games yet.";
    public static final String SAME_IDS = "gameid and playerid must be different.";
    public static final String GAMEID_USED_BY_PLAYER = "gameid is already used by a player.";
    public static final String PLAYERID_USED_BY_GAME = "playerid is already used by a game.";
    public static final String NO_PLAYERS = "There are no saved players yet.";

    public static final String READ_FAILED = "Could not read %s.";
    public static final String WRITE_FAILED = "Could not write %s.";
    public static final String BAD_LINE = "Line %d of %s is not a valid move.";
}
