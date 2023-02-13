package com.eighttree.bklogs.common.exception;

/**
 * 系统通用异常类
 *
 * @author zzh
 * @since 2023年2月13日14:26:55
 */
public class CustomMessageException extends RuntimeException {
    public CustomMessageException() {

    }

    public CustomMessageException(String message) {
        super(message);
    }
}
