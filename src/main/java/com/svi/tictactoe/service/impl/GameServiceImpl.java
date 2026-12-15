package com.svi.tictactoe.service.impl;

import com.svi.tictactoe.constant.ErrorMessages;
import com.svi.tictactoe.constant.ResponseMessages;
import com.svi.tictactoe.dto.request.SaveMoveRequest;
import com.svi.tictactoe.dto.response.ApiResponse;
import com.svi.tictactoe.dto.response.MessageResponse;
import com.svi.tictactoe.dto.response.MoveResponse;
import com.svi.tictactoe.exceptions.InvalidMoveException;
import com.svi.tictactoe.exceptions.RecordNotFoundException;
import com.svi.tictactoe.model.Move;
import com.svi.tictactoe.repository.GameRepository;
import com.svi.tictactoe.repository.PlayerRepository;
import com.svi.tictactoe.service.GameService;
import com.svi.tictactoe.utils.DateUtils;
import com.svi.tictactoe.utils.GameRules;
import com.svi.tictactoe.utils.MoveConverter;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class GameServiceImpl implements GameService {

    private GameRepository gameRepository;
    private PlayerRepository playerRepository;

    /** Needed by CDI. */
    protected GameServiceImpl() {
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
        List<Move> savedMoves = gameRepository.findMovesByGameId(move.getGameid()).orElse(new ArrayList<>());

        checkMove(move, savedMoves);

        playerRepository.addGame(move.getPlayerid(), move.getGameid());
        gameRepository.saveMove(move);
        return new MessageResponse(ResponseMessages.RECORD_SAVED);
    }

    /** The moves of a game, oldest first (ascending datesave). */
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

    /** Throws InvalidMoveException if the move breaks a Tic Tac Toe rule. */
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
