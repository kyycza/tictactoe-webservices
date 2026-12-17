package com.svi.service.impl;

import com.svi.constant.ErrorMessages;
import com.svi.constant.ResponseMessages;
import com.svi.dto.request.SaveMoveRequest;
import com.svi.dto.response.ApiResponse;
import com.svi.dto.response.GameResponse;
import com.svi.dto.response.MessageResponse;
import com.svi.dto.response.MoveResponse;
import com.svi.exceptions.InvalidMoveException;
import com.svi.exceptions.RecordNotFoundException;
import com.svi.mapper.MoveConverter;
import com.svi.model.Move;
import com.svi.repository.GameRepository;
import com.svi.repository.PlayerRepository;
import com.svi.service.GameService;
import com.svi.utils.DateUtils;
import com.svi.utils.GameRules;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class GameServiceImpl implements GameService {

    private final GameRepository gameRepository;
    private final PlayerRepository playerRepository;

    /** Needed by CDI to create its proxy; Payara then uses the @Inject constructor. */
    protected GameServiceImpl() {
        this.gameRepository = null;
        this.playerRepository = null;
    }

    @Inject
    public GameServiceImpl(GameRepository gameRepository, PlayerRepository playerRepository) {
        this.gameRepository = gameRepository;
        this.playerRepository = playerRepository;
    }

    /**
     * The request was already checked by @Valid in the controller.
     * Checks the date and the game rules, then saves the move.
     * synchronized: when both players save at the same time, one waits for the other.
     */
    @Override
    public synchronized MessageResponse saveMove(SaveMoveRequest request) {
        if (!DateUtils.isValid(request.getDatesave())) {
            throw new InvalidMoveException(ErrorMessages.DATESAVE_INVALID);
        }
        Move move = MoveConverter.toModel(request);
        checkIds(move);
        List<Move> savedMoves = gameRepository.findMovesByGameId(move.getGameid()).orElse(new ArrayList<>());

        checkMove(move, savedMoves);

        playerRepository.addGame(move.getPlayerid(), move.getGameid());
        gameRepository.saveMove(move);
        return new MessageResponse(ResponseMessages.RECORD_SAVED);
    }

    @Override
    public ApiResponse<MoveResponse> getMoves(String gameid) {
        List<Move> moves = gameRepository.findMovesByGameId(gameid)
                .orElseThrow(() -> new RecordNotFoundException(String.format(ErrorMessages.GAME_NOT_FOUND, gameid)));

        List<MoveResponse> list = moves.stream()
                .sorted(Comparator.comparing(Move::getDatesave))
                .map(MoveConverter::toResponse)
                .collect(Collectors.toList());

        return new ApiResponse<>(list, ResponseMessages.RECORDS_FOUND);
    }

    @Override
    public ApiResponse<GameResponse> getGames() {
        List<String> gameIds = gameRepository.findAllGameIds();
        if (gameIds.isEmpty()) {
            throw new RecordNotFoundException(ErrorMessages.NO_GAMES);
        }
        List<GameResponse> list = gameIds.stream()
                .map(GameResponse::new)
                .collect(Collectors.toList());
        return new ApiResponse<>(list, ResponseMessages.RECORDS_FOUND);
    }

    /** Throws InvalidMoveException if the move breaks a Tic Tac Toe rule. */
    /**
     * Game files and player files are both <id>.txt in the same folder,
     * so the same ID must never be used for a game and a player.
     */
    private void checkIds(Move move) {
        if (move.getGameid().equalsIgnoreCase(move.getPlayerid())) {
            throw new InvalidMoveException(ErrorMessages.SAME_IDS);
        }
        if (playerRepository.isPlayer(move.getGameid())) {
            throw new InvalidMoveException(ErrorMessages.GAMEID_USED_BY_PLAYER);
        }
        if (gameRepository.isGame(move.getPlayerid())) {
            throw new InvalidMoveException(ErrorMessages.PLAYERID_USED_BY_GAME);
        }
    }

    private void checkMove(Move move, List<Move> savedMoves) {
        String gameid = move.getGameid();

        if (GameRules.isFinished(savedMoves)) {
            throw new InvalidMoveException(String.format(ErrorMessages.GAME_FINISHED, gameid));
        }

        for (Move saved : savedMoves) {
            if (saved.getLocation() == move.getLocation()) {
                throw new InvalidMoveException(
                        String.format(ErrorMessages.LOCATION_TAKEN, move.getLocation(), gameid));
            }
        }

        // A player keeps the same symbol for the whole game...
        for (Move saved : savedMoves) {
            boolean samePlayer = saved.getPlayerid().equals(move.getPlayerid());
            if (samePlayer && saved.getSymbol() != move.getSymbol()) {
                throw new InvalidMoveException(String.format(ErrorMessages.PLAYER_HAS_OTHER_SYMBOL,
                        move.getPlayerid(), saved.getSymbol(), gameid));
            }
        }

        // ...and no other player can use it.
        for (Move saved : savedMoves) {
            boolean samePlayer = saved.getPlayerid().equals(move.getPlayerid());
            if (!samePlayer && saved.getSymbol() == move.getSymbol()) {
                throw new InvalidMoveException(
                        String.format(ErrorMessages.SYMBOL_TAKEN, move.getSymbol(), gameid));
            }
        }

        // Turns alternate: the same symbol can't move twice in a row.
        if (!savedMoves.isEmpty()) {
            Move lastMove = savedMoves.get(savedMoves.size() - 1);
            if (lastMove.getSymbol() == move.getSymbol()) {
                throw new InvalidMoveException(
                        String.format(ErrorMessages.NOT_YOUR_TURN, move.getSymbol(), move.getSymbol()));
            }
        }
    }
}
