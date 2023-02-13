package com.eighttree.bklogs.common.utils;

import com.eighttree.bklogs.common.exception.CustomMessageException;
import lombok.extern.slf4j.Slf4j;

/**
 * 系统校验 类
 *
 * @author Eighttree
 * @since 2023/2/13 14:43
 */
@Slf4j
public class Asserts {
    /**
     * 校验
     *
     * @param express 校验条件
     * @param message 失败提示
     */
    public static void validate(boolean express, String message) {
        if (express) {
            log.error(message);
            throw new RuntimeException(message);
        }
    }

    /**
     * 校验失败会返回前端提示信息
     *
     * @param express 校验条件
     * @param message 失败提示
     */
    public static void errorMessage(boolean express, String message) {
        if (express) {
            throw new CustomMessageException(message);
        }
    }
}
