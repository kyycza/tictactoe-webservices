package com.svi.service;

import com.svi.dto.request.SaveMoveRequest;
import com.svi.dto.response.ApiResponse;
import com.svi.dto.response.GameResponse;
import com.svi.dto.response.MessageResponse;
import com.svi.dto.response.MoveResponse;

public interface GameService {

    MessageResponse saveMove(SaveMoveRequest request);

    ApiResponse<MoveResponse> getMoves(String gameid);

    ApiResponse<GameResponse> getGames();
}
