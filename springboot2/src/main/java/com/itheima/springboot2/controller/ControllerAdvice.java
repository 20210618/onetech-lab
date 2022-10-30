package com.itheima.springboot2.controller;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * ControllerAdvice
 *
 * @author xinyuxinyuan
 * @since 2022/10/16
 */
@RestControllerAdvice
public class ControllerAdvice {
    @ExceptionHandler
    public void handler(Exception e){
        e.printStackTrace();
    }
}
