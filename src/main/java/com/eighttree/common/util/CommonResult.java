package com.eighttree.common.util;

import lombok.Data;

/**
 * @author 八棵树
 */
@Data
public class CommonResult<T> {
    /**
     * 成功状态码
     */
    public static final String STATUS_SUCCESS = "0";
    /**
     * 失败状态码
     */
    public static final String STATUS_FAILURE = "-1";
    /**
     * 成功时默认注释
     */
    public static final String DESC_SUCCESS = "操作成功！";
    /**
     * 失败时默认注释
     */
    public static final String DESC_FAILURE = "操作失败了";
    /**
     * 状态码
     */
    private String status;
    /**
     * 操作注释
     */
    private String desc;
    /**
     * 返回数据
     */
    private T result;

    private CommonResult(String status, String desc, T result) {
        this.status = status;
        this.desc = desc;
        this.result = result;
    }

    public static <T> CommonResult<T> create(String status, String desc, T result) {
        return new CommonResult<>(status, desc, result);
    }
}
