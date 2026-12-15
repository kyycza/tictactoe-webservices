package com.svi.tictactoe.dto.response;

import java.util.ArrayList;
import java.util.List;

/**
 * Returned when a request fails.
 * "msg" is the message from the specification; the web application shows it.
 * "details" says exactly what was wrong, to help when testing in Postman.
 */
public class ErrorResponse {

    private String msg;
    private List<String> details;

    public ErrorResponse() {
        this.details = new ArrayList<>();
    }

    public ErrorResponse(String msg, List<String> details) {
        this.msg = msg;
        this.details = details;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public List<String> getDetails() {
        return details;
    }

    public void setDetails(List<String> details) {
        this.details = details;
    }
}
