package com.eighttree.bklogs.common.exception;

import cn.dev33.satoken.exception.NotLoginException;
import com.eighttree.bklogs.common.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理
 *
 * @author Eighttree
 * @since 2023/2/13 14:54
 */
@Slf4j
@RestControllerAdvice
public class BasicExceptionHandler {

    @ExceptionHandler(value = Exception.class)
    public Result<?> resolverException(Exception e) {
        e.printStackTrace();
        return Result.error("服务器异常");
    }

    @ExceptionHandler(value = CustomException.class)
    public Result<?> resolverCustomMessageException(CustomException e) {
        e.printStackTrace();
        return Result.error(e.getMessage());
    }

    @ExceptionHandler(value = NotLoginException.class)
    public Result<?> resolveNotLoginException(NotLoginException e) {
        e.printStackTrace();
        return Result.error("用户未登录");
    }
}
