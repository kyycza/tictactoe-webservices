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

    protected PlayerServiceImpl() {
        this.playerRepository = null;
        this.gameRepository = null;
    }

    @Inject
    public PlayerServiceImpl(PlayerRepository playerRepository, GameRepository gameRepository) {
        this.playerRepository = playerRepository;
        this.gameRepository = gameRepository;
    }

    @Override
    public ApiResponse<GameResponse> getGames(String playerid) {
        List<String> gameIds = playerRepository.findGameIdsByPlayerId(playerid)
                .orElseThrow(() -> new RecordNotFoundException(String.format(ErrorMessages.PLAYER_NOT_FOUND, playerid)));

        List<GameResponse> list = gameIds.stream()
                .map(GameResponse::new)
                .collect(Collectors.toList());

        return new ApiResponse<>(list, ResponseMessages.RECORDS_FOUND);
    }

    @Override
    public ApiResponse<PlayerResponse> getPlayers() {
        Map<String, String> names = new HashMap<>();
        Map<String, String> lastPlayed = new HashMap<>();
        for (String gameid : gameRepository.findAllGameIds()) {
            for (Move move : gameRepository.findMovesByGameId(gameid).orElse(new ArrayList<>())) {
                String newest = lastPlayed.get(move.getPlayerid());
                if (newest == null || move.getDatesave().compareTo(newest) > 0) {
                    lastPlayed.put(move.getPlayerid(), move.getDatesave());
                    names.put(move.getPlayerid(), move.getPlayerName());
                }
            }
        }
        if (names.isEmpty()) {
            throw new RecordNotFoundException(ErrorMessages.NO_PLAYERS);
        }
        List<PlayerResponse> list = names.keySet().stream()
                .sorted(Comparator.comparing((String playerid) -> lastPlayed.get(playerid)).reversed()
                        .thenComparing(playerid -> names.get(playerid), String.CASE_INSENSITIVE_ORDER))
                .map(playerid -> new PlayerResponse(playerid, names.get(playerid)))
                .collect(Collectors.toList());
        return new ApiResponse<>(list, ResponseMessages.RECORDS_FOUND);
    }
}