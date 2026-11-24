/*
 * Copyright (c) 2022 心语心愿
 */

package org.xinyu.website.entity;

import lombok.Data;

/**
 * org.xinyu.website.entity.Response
 *
 * @author xinyuxinyuan
 * @since 2022/11/12 23:32
 */
@Data
public class Response<T> {
    private Integer code;
    private T data;
    private String msg;

    public static <T> Response<T> success(T data) {
        Response<T> response = new Response<>();
        response.data = data;
        response.code = 1;
        return response;
    }

    public static <T> Response<T> error(String msg) {
        Response<T> response = new Response<>();
        response.msg = msg;
        response.code = 0;
        return response;
    }
}
