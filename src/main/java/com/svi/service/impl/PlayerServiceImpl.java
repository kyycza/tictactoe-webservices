package com.svi.service.impl;

import com.svi.constant.ErrorMessages;
import com.svi.constant.ResponseMessages;
import com.svi.dto.response.ApiResponse;
import com.svi.dto.response.GameResponse;
import com.svi.dto.response.PlayerResponse;
import com.svi.exceptions.RecordNotFoundException;
import com.svi.model.Move;
import com.svi.repository.GameRepository;
import com.svi.repository.PlayerRepository;
import com.svi.service.PlayerService;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@ApplicationScoped
public class PlayerServiceImpl implements PlayerService {

    private final PlayerRepository playerRepository;
    private final GameRepository gameRepository;

    /** Needed by CDI to create its proxy; Payara then uses the @Inject constructor. */
    protected PlayerServiceImpl() {
        this.playerRepository = null;
        this.gameRepository = null;
    }

    @Inject
    public PlayerServiceImpl(PlayerRepository playerRepository, GameRepository gameRepository) {
        this.playerRepository = playerRepository;
        this.gameRepository = gameRepository;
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

    /** Every player found in the game files, with the name they last played under, sorted by name. */
    @Override
    public ApiResponse<PlayerResponse> getPlayers() {
        Map<String, String> names = new HashMap<>(); // playerid -> playerName
        for (String gameid : gameRepository.findAllGameIds()) {
            for (Move move : gameRepository.findMovesByGameId(gameid).orElse(new ArrayList<>())) {
                names.put(move.getPlayerid(), move.getPlayerName());
            }
        }
        if (names.isEmpty()) {
            throw new RecordNotFoundException(ErrorMessages.NO_PLAYERS);
        }
        List<PlayerResponse> list = names.entrySet().stream()
                .map(entry -> new PlayerResponse(entry.getKey(), entry.getValue()))
                .sorted(Comparator.comparing(PlayerResponse::getPlayerName, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
        return new ApiResponse<>(list, ResponseMessages.RECORDS_FOUND);
    }
}
