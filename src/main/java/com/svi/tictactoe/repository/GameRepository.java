package com.svi.tictactoe.repository;

import com.svi.tictactoe.model.Move;

import java.util.List;
import java.util.Optional;

/**
 * Access to the <gameid>.txt files.
 */
public interface GameRepository {

    /** The moves of a game in the order they were saved, or empty if <gameid>.txt doesn't exist. */
    Optional<List<Move>> findMovesByGameId(String gameid);

    /** Adds the move as one line to <gameid>.txt. */
    void saveMove(Move move);
}
