package com.eighttree.common.util;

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
    FAILED(-1, "请求失败"),

    /**
     * 携带自定义失败原因
     */
    FAILED_DESC(-2, "请求失败");

    /**
     * 状态码
     */
    private int status;
    /**
     * 描述
     */
    private String desc;

    ApiResultCode(int status, String desc) {
        this.status = status;
        this.desc = desc;
    }
}
