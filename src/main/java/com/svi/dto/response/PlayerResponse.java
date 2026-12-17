package com.svi.dto.response;

public class PlayerResponse {

    private String playerid;
    private String playerName;

    public PlayerResponse() {
    }

    public PlayerResponse(String playerid, String playerName) {
        this.playerid = playerid;
        this.playerName = playerName;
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
}
