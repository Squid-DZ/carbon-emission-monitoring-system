package com.carbon.monitoring.backend.exception;

import com.carbon.monitoring.backend.common.Result;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;


@ControllerAdvice("com.carbon.monitoring.backend.controller")
public class GlobalExceptionHandler {
    //Exception包含所有可抛出的异常
    @ExceptionHandler(Exception.class)
    @ResponseBody //返回json
    public Result error(Exception e){
        e.printStackTrace();
        return Result.error();
    }

    //    自定义异常捕获
    @ExceptionHandler(CustomException.class)
    @ResponseBody
    public Result error(CustomException e){
        e.printStackTrace();
        return Result.error(e.getCode(),e.getMsg());
    }
}
