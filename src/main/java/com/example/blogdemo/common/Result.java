package com.example.blogdemo.common;

import lombok.Data;

@Data
public class Result {
    private int code;  // 200成功，500失败
    private String msg;
    private Object data;

    // 成功返回
    public static Result success(Object data) {
        Result result = new Result();
        result.setCode(200);
        result.setMsg("成功");
        result.setData(data);
        return result;
    }

    // 失败返回
    public static Result error(String msg) {
        Result result = new Result();
        result.setCode(500);
        result.setMsg(msg);
        result.setData(null);
        return result;
    }
}