package com.svi.repository.impl;

import com.svi.constant.AppConstants;
import com.svi.constant.ErrorMessages;
import com.svi.exceptions.StorageException;
import com.svi.model.Move;
import com.svi.repository.FileStorage;
import com.svi.repository.GameRepository;
import com.svi.utils.MoveLineParser;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class GameRepositoryImpl implements GameRepository {

    private FileStorage fileStorage;

    /** Needed by CDI. */
    protected GameRepositoryImpl() {
    }

    @Inject
    public GameRepositoryImpl(FileStorage fileStorage) {
        this.fileStorage = fileStorage;
    }

    @Override
    public Optional<List<Move>> findMovesByGameId(String gameid) {
        Optional<List<String>> lines = fileStorage.readLines(gameid);
        if (!lines.isPresent()) {
            return Optional.empty();
        }
        List<Move> moves = new ArrayList<>();
        int lineNumber = 0;
        for (String line : lines.get()) {
            lineNumber++;
            Move move = MoveLineParser.fromLine(line);
            if (move == null) {
                throw new StorageException(String.format(ErrorMessages.BAD_LINE,
                        lineNumber, gameid + AppConstants.FILE_EXTENSION));
            }
            moves.add(move);
        }
        return Optional.of(moves);
    }

    @Override
    public void saveMove(Move move) {
        fileStorage.appendLine(move.getGameid(), MoveLineParser.toLine(move));
    }
}
