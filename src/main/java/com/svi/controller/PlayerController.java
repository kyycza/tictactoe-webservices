package com.svi.controller;

import com.svi.constant.AppConstants;
import com.svi.constant.ErrorMessages;
import com.svi.dto.response.ApiResponse;
import com.svi.dto.response.GameResponse;
import com.svi.dto.response.PlayerResponse;
import com.svi.service.PlayerService;

import javax.inject.Inject;
import javax.validation.constraints.Pattern;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/v1/players")
public class PlayerController {

    private final PlayerService playerService;

    public PlayerController() {
        this.playerService = null;
    }

    @Inject
    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPlayers() {
        ApiResponse<PlayerResponse> response = playerService.getPlayers();
        return Response.status(Response.Status.OK).entity(response).build();
    }

    @GET
    @Path("{playerid}/games")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getGames(@PathParam("playerid")
                             @Pattern(regexp = AppConstants.UUID_REGEX, message = ErrorMessages.PLAYERID_INVALID)
                             String playerid) {
        ApiResponse<GameResponse> response = playerService.getGames(playerid);
        return Response.status(Response.Status.OK).entity(response).build();
    }
}
