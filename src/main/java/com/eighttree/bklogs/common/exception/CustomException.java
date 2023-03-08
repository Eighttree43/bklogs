package com.eighttree.bklogs.common.exception;

/**
 * 系统通用异常类
 *
 * @author zzh
 * @since 2023年2月13日14:26:55
 */
public class CustomException extends RuntimeException {
    public CustomException() {

    }

    public CustomException(String message) {
        super(message);
    }

    /**
     * 如果flag==true，则抛出message异常
     *
     * @param flag    标记
     * @param message 异常信息
     */
    public static void throwBy(boolean flag, String message) {
        if (flag) {
            throw new CustomException(message);
        }
    }
}
