package com.svi.tictactoe.model;

import com.svi.tictactoe.enums.Symbol;

public class Move {

    private String gameid;      // which game
    private String playerid;    // who made the move
    private String playerName;  // the player's name
    private Symbol symbol;      // X or O
    private int location;       // which cell, 0 to 8
    private String datesave;    // when, e.g. 2021-11-11 01:00:00

    public Move() {
    }

    public Move(String gameid, String playerid, String playerName, Symbol symbol, int location, String datesave) {
        this.gameid = gameid;
        this.playerid = playerid;
        this.playerName = playerName;
        this.symbol = symbol;
        this.location = location;
        this.datesave = datesave;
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

    public Symbol getSymbol() {
        return symbol;
    }

    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }

    public int getLocation() {
        return location;
    }

    public void setLocation(int location) {
        this.location = location;
    }

    public String getDatesave() {
        return datesave;
    }

    public void setDatesave(String datesave) {
        this.datesave = datesave;
    }
}