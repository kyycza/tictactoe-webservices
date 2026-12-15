package com.svi.tictactoe.dto.response;

public class HealthResponse {

    private String status;
    private String msg;

    public HealthResponse() {
    }

    public HealthResponse(String status, String msg) {
        this.status = status;
        this.msg = msg;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
