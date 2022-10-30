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
    private boolean result;
    private T data;

    public Response() {
    }

    public Response(boolean result) {
        this.result = result;
    }

    public Response(boolean result, T data) {
        this.result = result;
        this.data = data;
    }
}
