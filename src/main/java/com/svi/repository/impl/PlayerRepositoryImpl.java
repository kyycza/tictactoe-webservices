package com.svi.repository.impl;

import com.svi.constant.AppConstants;
import com.svi.repository.FileStorage;
import com.svi.repository.PlayerRepository;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class PlayerRepositoryImpl implements PlayerRepository {

    private final FileStorage fileStorage;

    protected PlayerRepositoryImpl() {
        this.fileStorage = null;
    }

    @Inject
    public PlayerRepositoryImpl(FileStorage fileStorage) {
        this.fileStorage = fileStorage;
    }

    @Override
    public Optional<List<String>> findGameIdsByPlayerId(String playerid) {
        Optional<List<String>> lines = fileStorage.readLines(playerid);
        if (lines.isPresent() && isGameLines(lines.get())) {
            return Optional.empty(); // it's a game's file, not a player
        }
        return lines;
    }

    @Override
    public void addGame(String playerid, String gameid) {
        List<String> games = fileStorage.readLines(playerid).orElse(new ArrayList<>());
        if (!games.contains(gameid)) {
            fileStorage.appendLine(playerid, gameid);
        }
    }

    @Override
    public boolean isPlayer(String id) {
        List<String> lines = fileStorage.readLines(id).orElse(new ArrayList<>());
        return !lines.isEmpty() && !isGameLines(lines);
    }

    private boolean isGameLines(List<String> lines) {
        return !lines.isEmpty() && lines.get(0).contains(AppConstants.FIELD_DELIMITER);
    }
}
