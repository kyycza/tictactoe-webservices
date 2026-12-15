package com.svi.tictactoe.dto.response;

public class MoveResponse {

    private String gameid;
    private String playerid;
    private String playerName;
    private String symbol;
    private int location;
    private String datesave;

    public MoveResponse() {
    }

    public MoveResponse(String gameid, String playerid, String playerName,
                        String symbol, int location, String datesave) {
        this.gameid = gameid;
        this.playerid = playerid;
        this.playerName = playerName;
        this.symbol = symbol;
        this.location = location;
        this.datesave = datesave;
    }

}