package com.svi.tictactoe.service.impl;

import com.svi.tictactoe.constant.ErrorMessages;
import com.svi.tictactoe.constant.ResponseMessages;
import com.svi.tictactoe.dto.response.ApiResponse;
import com.svi.tictactoe.dto.response.GameResponse;
import com.svi.tictactoe.exceptions.RecordNotFoundException;
import com.svi.tictactoe.repository.PlayerRepository;
import com.svi.tictactoe.service.PlayerService;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class PlayerServiceImpl implements PlayerService {

    private PlayerRepository playerRepository;

    /** Needed by CDI. */
    protected PlayerServiceImpl() {
    }

    @Inject
    public PlayerServiceImpl(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    /** The game IDs in <playerid>.txt. */
    @Override
    public ApiResponse<GameResponse> getGames(String playerid) {
        List<String> gameIds = playerRepository.findGameIdsByPlayerId(playerid)
                .orElseThrow(() -> new RecordNotFoundException(String.format(ErrorMessages.PLAYER_NOT_FOUND, playerid)));

        List<GameResponse> list = gameIds.stream()
                .map(GameResponse::new)
                .collect(Collectors.toList());

        return new ApiResponse<>(list, ResponseMessages.RECORDS_FOUND);
    }
}
