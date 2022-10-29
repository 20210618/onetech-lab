package com.itheima.reggie.common;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

/**
 * Response
 *
 * @author xinyuxinyuan
 * @since 2022/10/29
 */
@Slf4j
@Data
public class Response<T> {
    private Integer code; //编码：1成功，0和其它数字为失败

    private String msg; //错误信息

    private T data; //数据

    private Map<String, T> map; //动态数据

    public static <T> Response<T> success(T data) {
        Response<T> response = new Response<T>();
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

    public Response<T> add(String key, T value) {
        this.map = new HashMap<>();
        this.map.put(key, value);
        return this;
    }
}
