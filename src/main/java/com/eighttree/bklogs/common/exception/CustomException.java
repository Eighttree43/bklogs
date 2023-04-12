package com.eighttree.bklogs.common.exception;

import lombok.Getter;

/**
 * 系统通用异常类
 *
 * @author zzh
 * @since 2023年2月13日14:26:55
 */
@Getter
public class CustomException extends RuntimeException {
    private final boolean isPrintable;

    public CustomException(String message, boolean isPrintable) {
        super(message);
        this.isPrintable = isPrintable;
    }

    /**
     * 如果flag==true，则抛出message异常
     *
     * @param flag    标记
     * @param message 异常信息
     */
    public static void throwBy(boolean flag, String message) {
        if (flag) {
            throw new CustomException(message, true);
        }
    }

    /**
     * 如果flag==true，则抛出message异常
     *
     * @param flag        标记
     * @param message     异常信息
     * @param isPrintable 是否打印报错
     */
    public static void throwBy(boolean flag, String message, boolean isPrintable) {
        if (flag) {
            throw new CustomException(message, isPrintable);
        }
    }
}
