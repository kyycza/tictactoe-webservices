package com.svi.tictactoe.service;

import com.svi.tictactoe.dto.response.ApiResponse;
import com.svi.tictactoe.dto.response.GameResponse;

public interface PlayerService {

    ApiResponse<GameResponse> getGames(String playerid);
}
