package com.svi.controller;

import com.svi.dto.response.HealthResponse;
import com.svi.service.HealthService;

import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/v1/health")
public class HealthController {

    private final HealthService healthService;

    public HealthController() {
        this.healthService = null;
    }

    @Inject
    public HealthController(HealthService healthService) {
        this.healthService = healthService;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response check() {
        HealthResponse response = healthService.check();
        return Response.status(Response.Status.OK).entity(response).build();
    }
}
