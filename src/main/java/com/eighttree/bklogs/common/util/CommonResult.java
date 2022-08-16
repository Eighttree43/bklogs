package com.eighttree.bklogs.common.util;

import lombok.Getter;

/**
 * @author 八棵树
 */
@Getter
public  class CommonResult<T> {
    /**
     * 状态码
     */
    private int status;
    /**
     * 操作注释
     */
    private String desc;
    /**
     * 返回数据
     */
    private T result;

    private CommonResult(int status, String desc, T result) {
        this.status = status;
        this.desc = desc;
        this.result = result;
    }

    public static <T> CommonResult<T> create(int status, String desc, T result) {
        return new CommonResult<>(status, desc, result);
    }
}
