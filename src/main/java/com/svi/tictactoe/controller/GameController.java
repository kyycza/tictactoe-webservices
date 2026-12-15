package com.svi.tictactoe.controller;

import com.svi.tictactoe.constant.AppConstants;
import com.svi.tictactoe.constant.ErrorMessages;
import com.svi.tictactoe.dto.request.SaveMoveRequest;
import com.svi.tictactoe.dto.response.ApiResponse;
import com.svi.tictactoe.dto.response.MessageResponse;
import com.svi.tictactoe.dto.response.MoveResponse;
import com.svi.tictactoe.service.GameService;

import javax.inject.Inject;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/v1/games")
public class GameController {

    private GameService gameService;

    public GameController() {
    }

    @Inject
    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @POST
    @Path("save")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response saveMove(@NotNull(message = ErrorMessages.BODY_REQUIRED) @Valid SaveMoveRequest request) {
        MessageResponse response = gameService.saveMove(request);
        return Response.status(Response.Status.OK).entity(response).build();
    }

    @GET
    @Path("{gameid}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getMoves(@PathParam("gameid")
                             @Pattern(regexp = AppConstants.UUID_REGEX, message = ErrorMessages.GAMEID_INVALID)
                             String gameid) {
        ApiResponse<MoveResponse> response = gameService.getMoves(gameid);
        return Response.status(Response.Status.OK).entity(response).build();
    }
}
