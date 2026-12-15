package com.svi.tictactoe.utils;

import com.svi.tictactoe.constant.AppConstants;
import com.svi.tictactoe.enums.Symbol;
import com.svi.tictactoe.model.Move;

import java.util.List;

/**
 * Tic Tac Toe rules used to check a move before it is saved.
 * Cells are numbered 0 to 8, left to right, top to bottom.
 */
public final class GameRules {

    private static final int[][] WIN_LINES = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
            {0, 4, 8}, {2, 4, 6}
    };

    private GameRules() {
    }

    /** The board after the given moves: each cell holds a Symbol or null. */
    public static Symbol[] toBoard(List<Move> moves) {
        Symbol[] board = new Symbol[AppConstants.BOARD_SIZE];
        for (Move move : moves) {
            board[move.getLocation()] = move.getSymbol();
        }
        return board;
    }

    /** True if someone has three in a row or every cell is filled. */
    public static boolean isFinished(List<Move> moves) {
        Symbol[] board = toBoard(moves);
        return hasWinner(board) || moves.size() >= AppConstants.BOARD_SIZE;
    }

    private static boolean hasWinner(Symbol[] board) {
        for (int[] line : WIN_LINES) {
            Symbol first = board[line[0]];
            if (first != null && first == board[line[1]] && first == board[line[2]]) {
                return true;
            }
        }
        return false;
    }
}
