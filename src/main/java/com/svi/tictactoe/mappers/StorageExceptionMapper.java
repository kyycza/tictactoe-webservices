package com.svi.tictactoe.mappers;

import com.svi.tictactoe.constant.ResponseMessages;
import com.svi.tictactoe.exceptions.StorageException;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import java.util.logging.Level;
import java.util.logging.Logger;

@Provider
public class StorageExceptionMapper implements ExceptionMapper<StorageException> {

    private static final Logger LOG = Logger.getLogger(StorageExceptionMapper.class.getName());

    @Override
    public Response toResponse(StorageException e) {
        LOG.log(Level.SEVERE, e.getMessage(), e);
        return ErrorResponseBuilder.build(Response.Status.INTERNAL_SERVER_ERROR, ResponseMessages.SERVER_ERROR, e.getMessage());
    }
}