package com.svi.tictactoe.mappers;

import com.svi.tictactoe.constant.ResponseMessages;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import java.util.List;
import java.util.stream.Collectors;

/**
 * A @NotNull, @NotBlank, @Pattern... rule failed.
 *  - in the save request body          -> 400 "Record could not be saved."
 *  - in an ID in the address (path)    -> 400 "Invalid request."
 * "details" lists every problem found.
 */
@Provider
public class ConstraintViolationExceptionMapper implements ExceptionMapper<ConstraintViolationException> {

    private static final String SAVE_METHOD = "saveMove";

    @Override
    public Response toResponse(ConstraintViolationException e) {
        List<String> details = e.getConstraintViolations().stream()
                .map(ConstraintViolation::getMessage) //each prob's text
                .distinct() // drop duplicates
                .sorted() //keeps the order the same
                .collect(Collectors.toList()); // into a list

        boolean fromSave = e.getConstraintViolations().stream()
                .anyMatch(v -> v.getPropertyPath().toString().startsWith(SAVE_METHOD));
        String msg = fromSave ? ResponseMessages.RECORD_NOT_SAVED : ResponseMessages.INVALID_REQUEST;

        return ErrorResponseBuilder.build(Response.Status.BAD_REQUEST, msg, details);
    }
}
