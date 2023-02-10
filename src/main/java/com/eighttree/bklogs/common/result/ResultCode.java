package com.eighttree.bklogs.common.result;

import lombok.Getter;

/**
 * @author 八棵树
 */
@Getter
public enum ResultCode {
    /**
     * 成功
     */
    SUCCESS(200, "请求成功"),
    /**
     * 失败
     */
    FAILED(500, "服务器内部错误"),
    /**
     * 未登录
     */
    UN_LOGIN(-2, "未登录"),
    /**
     * 权限出错
     */
    NO_AUTHORITIES(-3, "权限出错");

    /**
     * 状态码
     */
    private final int code;
    /**
     * 描述
     */
    private final String message;

    ResultCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
