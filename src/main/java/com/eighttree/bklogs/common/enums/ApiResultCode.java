package com.eighttree.bklogs.common.enums;

import lombok.Getter;

/**
 * @author 八棵树
 */
@Getter
public enum ApiResultCode {
    /**
     * 成功
     */
    SUCCESS(0, "请求成功"),
    /**
     * 失败
     */
    FAILED(-1, "服务器内部错误"),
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
    private final int status;
    /**
     * 描述
     */
    private final String desc;

    ApiResultCode(int status, String desc) {
        this.status = status;
        this.desc = desc;
    }
}
