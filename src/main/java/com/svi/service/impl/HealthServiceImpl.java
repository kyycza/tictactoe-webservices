package com.svi.service.impl;

import com.svi.constant.ResponseMessages;
import com.svi.dto.response.HealthResponse;
import com.svi.enums.HealthStatus;
import com.svi.service.HealthService;

import javax.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class HealthServiceImpl implements HealthService {

    @Override
    public HealthResponse check() {
        return new HealthResponse(HealthStatus.UP.name(), ResponseMessages.SERVICE_UP);
    }
}
