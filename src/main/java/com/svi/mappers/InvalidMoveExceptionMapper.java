package com.svi.mappers;

import com.svi.constant.ResponseMessages;
import com.svi.exceptions.InvalidMoveException;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

@Provider
public class InvalidMoveExceptionMapper implements ExceptionMapper<InvalidMoveException> {

    @Override
    public Response toResponse(InvalidMoveException e) {
        return ErrorResponseBuilder.build(Response.Status.BAD_REQUEST, ResponseMessages.RECORD_NOT_SAVED, e.getMessage());
    }
}