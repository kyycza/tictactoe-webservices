package com.svi.tictactoe.service;

import com.svi.tictactoe.dto.request.SaveMoveRequest;
import com.svi.tictactoe.dto.response.ApiResponse;
import com.svi.tictactoe.dto.response.MessageResponse;
import com.svi.tictactoe.dto.response.MoveResponse;

public interface GameService {

    MessageResponse saveMove(SaveMoveRequest request);

    ApiResponse<MoveResponse> getMoves(String gameid);
}
