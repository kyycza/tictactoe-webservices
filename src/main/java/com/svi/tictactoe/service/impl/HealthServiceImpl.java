package com.svi.tictactoe.service.impl;

import com.svi.tictactoe.dto.response.HealthResponse;
import com.svi.tictactoe.enums.HealthStatus;
import com.svi.tictactoe.service.HealthService;

import javax.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class HealthServiceImpl implements HealthService {

    @Override
    public HealthResponse check() {
        return new HealthResponse(HealthStatus.UP.name(), "Service is running.");
    }
}
