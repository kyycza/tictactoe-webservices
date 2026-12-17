package com.svi.repository;

import java.util.List;
import java.util.Optional;

/**
 * Access to the <playerid>.txt files.
 */
public interface PlayerRepository {

    /** The game IDs of a player, or empty if <playerid>.txt doesn't exist. */
    Optional<List<String>> findGameIdsByPlayerId(String playerid);

    /** Adds the game ID to <playerid>.txt if it isn't there yet. */
    void addGame(String playerid, String gameid);

    boolean isPlayer(String id);
}
