package com.eighttree.bklogs.common.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理
 *
 * @author Eighttree
 */
@Slf4j
@RestControllerAdvice
public class ControllerExceptionAdvice {
    /**
     * 参数校验异常
     *
     * @param e 异常
     * @return 异常
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<String> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        ObjectError o = e.getBindingResult().getAllErrors().get(0);
        log.error(o.getDefaultMessage());
        return Result.error(o.getDefaultMessage());
    }

    /**
     * 普通异常
     *
     * @param e 异常
     * @return 异常
     */
    @ExceptionHandler(Exception.class)
    public Result<String> exceptionHandler(Exception e) {
        log.error(e.getMessage());
        e.printStackTrace();
        return Result.error(e.getMessage());
    }
}
