package com.svi.mappers;

import com.svi.constant.ErrorMessages;
import com.svi.constant.ResponseMessages;

import javax.json.bind.JsonbException;
import javax.ws.rs.ProcessingException;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Catches every exception the other mappers don't, so every response still has a "msg".
 *  - body is not JSON / wrong type (e.g. "location": "four")  -> 400 Record could not be saved.
 *  - unknown path                                             -> 404 Path not found.
 *  - wrong method (e.g. PUT /games/save)                      -> 405 Method not allowed.
 *  - body is not sent as JSON (e.g. Content-Type: text/plain) -> 415 Unsupported media type.
 *  - anything else                                            -> 500 The server ran into an unexpected exception.
 */
@Provider
public class GlobalExceptionMapper implements ExceptionMapper<Throwable> {

    private static final Logger LOG = Logger.getLogger(GlobalExceptionMapper.class.getName());

    @Override
    public Response toResponse(Throwable e) {
        if (isBadJson(e)) {
            return ErrorResponseBuilder.build(Response.Status.BAD_REQUEST,
                    ResponseMessages.RECORD_NOT_SAVED, ErrorMessages.BODY_INVALID);
        }
        if (e instanceof WebApplicationException) {
            int status = ((WebApplicationException) e).getResponse().getStatus();
            if (status == Response.Status.NOT_FOUND.getStatusCode()) {
                return ErrorResponseBuilder.build(Response.Status.NOT_FOUND, ResponseMessages.PATH_NOT_FOUND, (String) null);
            }
            if (status == Response.Status.METHOD_NOT_ALLOWED.getStatusCode()) {
                return ErrorResponseBuilder.build(Response.Status.METHOD_NOT_ALLOWED,
                        ResponseMessages.METHOD_NOT_ALLOWED, (String) null);
            }
            if (status == Response.Status.UNSUPPORTED_MEDIA_TYPE.getStatusCode()) {
                return ErrorResponseBuilder.build(Response.Status.UNSUPPORTED_MEDIA_TYPE,
                        ResponseMessages.UNSUPPORTED_MEDIA_TYPE, (String) null);
            }
            if (status == Response.Status.BAD_REQUEST.getStatusCode()) {
                return ErrorResponseBuilder.build(Response.Status.BAD_REQUEST,
                        ResponseMessages.RECORD_NOT_SAVED, ErrorMessages.BODY_INVALID);
            }
        }
        LOG.log(Level.SEVERE, "Unexpected exception", e);
        return ErrorResponseBuilder.build(Response.Status.INTERNAL_SERVER_ERROR, ResponseMessages.SERVER_ERROR, (String) null);
    }

    /** True if the exception, or one of its causes, comes from reading a bad JSON body. */
    private boolean isBadJson(Throwable e) {
        for (Throwable cause = e; cause != null; cause = cause.getCause()) {
            if (cause instanceof JsonbException || cause instanceof ProcessingException) {
                return true;
            }
        }
        return false;
    }
}
