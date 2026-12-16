package com.svi.tictactoe.mappers;

import com.svi.tictactoe.constant.ResponseMessages;
import com.svi.tictactoe.exceptions.RecordNotFoundException;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

@Provider
public class RecordNotFoundExceptionMapper implements ExceptionMapper<RecordNotFoundException> {

    @Override
    public Response toResponse(RecordNotFoundException e) {
        return ErrorResponseBuilder.build(Response.Status.NOT_FOUND, ResponseMessages.RECORD_NOT_FOUND, e.getMessage());
    }
}