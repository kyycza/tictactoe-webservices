package com.svi.service;

import com.svi.dto.response.ApiResponse;
import com.svi.dto.response.GameResponse;
import com.svi.dto.response.PlayerResponse;

public interface PlayerService {

    ApiResponse<GameResponse> getGames(String playerid);

    ApiResponse<PlayerResponse> getPlayers();
}
