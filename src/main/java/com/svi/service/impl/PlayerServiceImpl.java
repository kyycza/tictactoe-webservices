package com.svi.service.impl;

import com.svi.constant.ErrorMessages;
import com.svi.constant.ResponseMessages;
import com.svi.dto.response.ApiResponse;
import com.svi.dto.response.GameResponse;
import com.svi.exceptions.RecordNotFoundException;
import com.svi.repository.PlayerRepository;
import com.svi.service.PlayerService;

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
