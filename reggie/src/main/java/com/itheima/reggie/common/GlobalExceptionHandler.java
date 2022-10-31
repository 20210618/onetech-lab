package com.itheima.reggie.common;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLIntegrityConstraintViolationException;

/**
 * GlobalExceptionHandler
 * 全局异常处理
 *
 * @author xinyuxinyuan
 * @since 2022/10/30
 */
@Slf4j
@ResponseBody
@ControllerAdvice(annotations = {Controller.class, RestController.class})
public class GlobalExceptionHandler {
    /**
     * 异常处理方法
     *
     * @param ex 异常
     * @return 异常消息
     */
    @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
    public Response<String> exceptionHandler(SQLIntegrityConstraintViolationException ex) {
        String message = ex.getMessage();
        log.error(message);
        if (message.contains("Duplicate entry")) {
            String[] spilt = message.split(" ");
            String msg = spilt[2] + "已存在";
            return Response.error(msg);
        }
        return Response.error("未知错误");
    }

    /**
     * 异常处理方法
     *
     * @param ex 异常
     * @return 异常消息
     */
    @ExceptionHandler(CustomException.class)
    public Response<String> exceptionHandler(CustomException ex) {
        String message = ex.getMessage();
        log.error(message);
        return Response.error(message);
    }
}
