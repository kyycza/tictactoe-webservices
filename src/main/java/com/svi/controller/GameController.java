package com.svi.controller;

import com.svi.constant.AppConstants;
import com.svi.constant.ErrorMessages;
import com.svi.dto.request.SaveMoveRequest;
import com.svi.dto.response.ApiResponse;
import com.svi.dto.response.GameResponse;
import com.svi.dto.response.MessageResponse;
import com.svi.dto.response.MoveResponse;
import com.svi.service.GameService;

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

    private final GameService gameService;

    public GameController() {
        this.gameService = null;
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
    @Produces(MediaType.APPLICATION_JSON)
    public Response getGames() {
        ApiResponse<GameResponse> response = gameService.getGames();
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
