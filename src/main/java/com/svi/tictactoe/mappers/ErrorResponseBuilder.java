package com.svi.tictactoe.mappers;

import com.svi.tictactoe.dto.response.ErrorResponse;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.Collections;
import java.util.List;

/**
 * Builds the JSON error responses returned by the exception mappers.
 */
final class ErrorResponseBuilder {

    private ErrorResponseBuilder() {
    }

    static Response build(Response.Status status, String msg, List<String> details) {
        return Response.status(status)
                .entity(new ErrorResponse(msg, details))
                .type(MediaType.APPLICATION_JSON)
                .build();
    }

    static Response build(Response.Status status, String msg, String detail) {
        List<String> details = detail == null ? Collections.<String>emptyList() : Collections.singletonList(detail);
        return build(status, msg, details);
    }
}
