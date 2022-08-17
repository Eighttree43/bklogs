package com.eighttree.bklogs.common.util;

import com.eighttree.bklogs.common.enums.ApiResultCode;

/**
 * @author 八棵树
 */
public abstract class ApiResult {

    public <T> CommonResult<T> success(int status, String desc, T result) {
        return CommonResult.create(status, desc, result);
    }

    public <T> CommonResult<T> success(String desc, T result) {
        return CommonResult.create(ApiResultCode.SUCCESS.getStatus(), desc, result);
    }

    public <T> CommonResult<T> success(T result) {
        return CommonResult.create(ApiResultCode.SUCCESS.getStatus(), ApiResultCode.SUCCESS.getDesc(), result);
    }

    public <T> CommonResult<T> success() {
        return CommonResult.create(ApiResultCode.SUCCESS.getStatus(), ApiResultCode.SUCCESS.getDesc(), null);
    }

    public <T> CommonResult<T> failure(int status, String desc, T result) {
        return CommonResult.create(status, desc, result);
    }

    public <T> CommonResult<T> failure(String desc, T result) {
        return CommonResult.create(ApiResultCode.FAILED.getStatus(), desc, result);
    }

    public <T> CommonResult<T> failure(T result) {
        return CommonResult.create(ApiResultCode.FAILED.getStatus(), ApiResultCode.FAILED.getDesc(), result);
    }

    public <T> CommonResult<T> failure() {
        return CommonResult.create(ApiResultCode.FAILED.getStatus(), ApiResultCode.FAILED.getDesc(), null);
    }
}
