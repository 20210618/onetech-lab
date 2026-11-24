package com.itheima.reggie.common;

import java.io.Serial;

/**
 * CustomException
 *
 * @author xinyuxinyuan
 * @since 2022/10/31
 */
public class CustomException extends RuntimeException{
    @Serial
    private static final long serialVersionUID = 1692201139310590555L;

    public CustomException(String message) {
        super(message);
    }
}
