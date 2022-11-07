package com.itheima.springboot2.entity;

import lombok.Data;

/**
 * Response
 *
 * @author xinyuxinyuan
 * @since 2022/10/15
 */
@Data
public class Response<T> {
    private String result;

    private String msg;

    private T data;

    public Response() {
    }

    public static <T> Response<T> success(T data) {
        Response<T> response = new Response<>();
        response.result = "SUCCESS";
        response.data = data;
        return response;
    }

    public static <T> Response<T> error(String msg) {
        Response<T> response = new Response<>();
        response.result = "ERROR";
        response.msg = msg;
        return response;
    }
}
