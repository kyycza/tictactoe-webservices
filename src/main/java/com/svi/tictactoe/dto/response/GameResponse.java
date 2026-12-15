package com.svi.tictactoe.dto.response;

public class GameResponse {

    private String gameid;

    public GameResponse() {
    }

    public GameResponse(String gameid) {
        this.gameid = gameid;
    }

    public String getGameid() {
        return gameid;
    }

    public void setGameid(String gameid) {
        this.gameid = gameid;
    }
}