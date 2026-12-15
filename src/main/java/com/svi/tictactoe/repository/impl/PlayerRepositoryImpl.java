package com.svi.tictactoe.repository.impl;

import com.svi.tictactoe.repository.FileStorage;
import com.svi.tictactoe.repository.PlayerRepository;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class PlayerRepositoryImpl implements PlayerRepository {

    private FileStorage fileStorage;

    /** Needed by CDI. */
    protected PlayerRepositoryImpl() {
    }

    @Inject
    public PlayerRepositoryImpl(FileStorage fileStorage) {
        this.fileStorage = fileStorage;
    }

    @Override
    public Optional<List<String>> findGameIdsByPlayerId(String playerid) {
        return fileStorage.readLines(playerid);
    }

    @Override
    public void addGame(String playerid, String gameid) {
        List<String> games = fileStorage.readLines(playerid).orElse(new ArrayList<>());
        if (!games.contains(gameid)) {
            fileStorage.appendLine(playerid, gameid);
        }
    }
}
