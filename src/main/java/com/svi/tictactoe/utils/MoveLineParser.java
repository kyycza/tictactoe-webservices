package com.svi.tictactoe.utils;

import com.svi.tictactoe.constant.AppConstants;
import com.svi.tictactoe.enums.Symbol;
import com.svi.tictactoe.model.Move;

public final class MoveLineParser {

    private static final int FIELDS = 6;

    private MoveLineParser() {
    }

    public static String toLine(Move move) {
        return String.join(AppConstants.FIELD_DELIMITER,
                move.getGameid(),
                move.getPlayerid(),
                move.getPlayerName(),
                move.getSymbol().name(),
                String.valueOf(move.getLocation()),
                move.getDatesave());
    }

    public static Move fromLine(String line) {
        String[] parts = line.split(AppConstants.FIELD_DELIMITER, -1);
        if (parts.length != FIELDS) {
            return null;
        }
        try {
            return new Move(
                    parts[0].trim(),                        // gameid
                    parts[1].trim(),                        // playerid
                    parts[2].trim(),                        // playerName
                    Symbol.valueOf(parts[3].trim()),        // "X" -> Symbol.X
                    Integer.parseInt(parts[4].trim()),      // "4" -> 4
                    parts[5].trim());                       // datesave
        } catch (IllegalArgumentException e) {
            return null;   // e.g. symbol "Z" or location "four"
        }
    }
}