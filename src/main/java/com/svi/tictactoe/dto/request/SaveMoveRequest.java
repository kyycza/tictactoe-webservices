package com.svi.tictactoe.dto.request;

import com.svi.tictactoe.constant.AppConstants;
import com.svi.tictactoe.constant.ErrorMessages;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

/**
 * Body of POST /api/v1/games/save.
 * The annotations are the rules each field must follow.
 */
public class SaveMoveRequest {

    // required, must be a UUID
    @NotBlank(message = ErrorMessages.GAMEID_REQUIRED)
    @Pattern(regexp = AppConstants.UUID_REGEX, message = ErrorMessages.GAMEID_INVALID)
    private String gameid;

    // required, must be a UUID
    @NotBlank(message = ErrorMessages.PLAYERID_REQUIRED)
    @Pattern(regexp = AppConstants.UUID_REGEX, message = ErrorMessages.PLAYERID_INVALID)
    private String playerid;

    // required, max 12 characters, no commas
    @NotBlank(message = ErrorMessages.PLAYERNAME_REQUIRED)
    @Size(max = AppConstants.MAX_NAME_LENGTH, message = ErrorMessages.PLAYERNAME_TOO_LONG)
    @Pattern(regexp = AppConstants.NAME_REGEX, message = ErrorMessages.PLAYERNAME_INVALID)
    private String playerName;

    // required, X or O
    @NotBlank(message = ErrorMessages.SYMBOL_REQUIRED)
    @Pattern(regexp = AppConstants.SYMBOL_REGEX, message = ErrorMessages.SYMBOL_INVALID)
    private String symbol;

    // required, a number from 0 to 8 (Integer, not int, so "missing" can be caught)
    @NotNull(message = ErrorMessages.LOCATION_REQUIRED)
    @Min(value = AppConstants.FIRST_CELL, message = ErrorMessages.LOCATION_INVALID)
    @Max(value = AppConstants.LAST_CELL, message = ErrorMessages.LOCATION_INVALID)
    private Integer location;

    // required, format yyyy-MM-dd HH:mm:ss
    @NotBlank(message = ErrorMessages.DATESAVE_REQUIRED)
    @Pattern(regexp = AppConstants.DATE_REGEX, message = ErrorMessages.DATESAVE_INVALID)
    private String datesave;

    public SaveMoveRequest() {
    }

    public String getGameid() {
        return gameid;
    }

    public void setGameid(String gameid) {
        this.gameid = gameid;
    }

    public String getPlayerid() {
        return playerid;
    }

    public void setPlayerid(String playerid) {
        this.playerid = playerid;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public Integer getLocation() {
        return location;
    }

    public void setLocation(Integer location) {
        this.location = location;
    }

    public String getDatesave() {
        return datesave;
    }

    public void setDatesave(String datesave) {
        this.datesave = datesave;
    }
}