package com.svi.repository;

import com.svi.model.Move;

import java.util.List;
import java.util.Optional;

/**
 * Access to the <gameid>.txt files.
 */
public interface GameRepository {

    /** The moves of a game in the order they were saved, or empty if <gameid>.txt doesn't exist. */
    Optional<List<Move>> findMovesByGameId(String gameid);

    void saveMove(Move move);

    List<String> findAllGameIds();

    boolean isGame(String id);
}
