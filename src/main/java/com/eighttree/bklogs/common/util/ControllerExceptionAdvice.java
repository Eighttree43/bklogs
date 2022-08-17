package com.eighttree.bklogs.common.util;

import com.eighttree.bklogs.common.enums.ApiResultCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindException;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author Eighttree
 */
@Slf4j
@RestControllerAdvice
public class ControllerExceptionAdvice extends ApiResult {
    /**
     * 统一校验异常
     *
     * @param e 异常
     * @return 异常
     */
    @ExceptionHandler(BindException.class)
    public CommonResult<String> exceptionHandler(BindException e) {
        ObjectError o = e.getBindingResult().getAllErrors().get(0);
        log.error(o.getDefaultMessage());
        return failure(ApiResultCode.FAILED.getStatus(), ApiResultCode.FAILED.getDesc(), o.getDefaultMessage());
    }

    /**
     * 普通异常
     *
     * @param e 异常
     * @return 异常
     */
    @ExceptionHandler(RuntimeException.class)
    public CommonResult<String> exceptionHandler(RuntimeException e) {
        log.error(e.getMessage());
        e.printStackTrace();
        return failure(ApiResultCode.FAILED.getStatus(), ApiResultCode.FAILED.getDesc(), e.getMessage());
    }
}
