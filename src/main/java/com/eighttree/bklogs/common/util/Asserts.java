package com.eighttree.bklogs.common.util;

/**
 * 校验
 *
 * @author Eighttree
 */
public class Asserts {
    /**
     * 系统数据校验
     *
     * @param express true-抛异常
     * @param msg     异常消息
     */
    public static void validate(boolean express, String msg) {
        if (express) {
            throw new RuntimeException(msg);
        }
    }
}
