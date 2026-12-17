package com.svi.mapper;

import com.svi.dto.request.SaveMoveRequest;
import com.svi.dto.response.MoveResponse;
import com.svi.enums.Symbol;
import com.svi.model.Move;

public final class MoveConverter {

    private MoveConverter() {
    }

    public static Move toModel(SaveMoveRequest request) {
        return new Move(
                request.getGameid().trim(),
                request.getPlayerid().trim(),
                request.getPlayerName().trim(),
                Symbol.valueOf(request.getSymbol().trim()),
                request.getLocation(),
                request.getDatesave().trim());
    }

    public static MoveResponse toResponse(Move move) {
        return new MoveResponse(
                move.getGameid(),
                move.getPlayerid(),
                move.getPlayerName(),
                move.getSymbol().name(),
                move.getLocation(),
                move.getDatesave());
    }
}