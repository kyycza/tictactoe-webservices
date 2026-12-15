package com.svi.tictactoe.dto.response;

import java.util.List;

public class ApiResponse<T> {

    private List<T> list;
    private String msg;

    public ApiResponse() {
    }

    public ApiResponse(List<T> list, String msg) {
        this.list = list;
        this.msg = msg;
    }

    public List<T> getList() {
        return list;
    }

    public void setList(List<T> list) {
        this.list = list;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
