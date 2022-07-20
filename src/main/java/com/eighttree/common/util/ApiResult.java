package com.eighttree.common.util;

/**
 * @author 八棵树
 */
public abstract class ApiResult {
    public <T> CommonResult<T> success(String status, String desc, T result) {
        return CommonResult.create(status, desc, result);
    }

    public <T> CommonResult<T> success(String desc, T result) {
        return CommonResult.create(CommonResult.STATUS_SUCCESS, desc, result);
    }

    public <T> CommonResult<T> success(T result) {
        return CommonResult.create(CommonResult.STATUS_SUCCESS, CommonResult.DESC_SUCCESS, result);
    }

    public <T> CommonResult<T> success() {
        return CommonResult.create(CommonResult.STATUS_SUCCESS, CommonResult.DESC_SUCCESS, null);
    }

    public <T> CommonResult<T> failure(String status, String desc, T result) {
        return CommonResult.create(status, desc, result);
    }

    public <T> CommonResult<T> failure(String desc, T result) {
        return CommonResult.create(CommonResult.STATUS_FAILURE, desc, result);
    }

    public <T> CommonResult<T> failure(T result) {
        return CommonResult.create(CommonResult.STATUS_FAILURE, CommonResult.DESC_FAILURE, result);
    }

    public <T> CommonResult<T> failure() {
        return CommonResult.create(CommonResult.STATUS_FAILURE, CommonResult.DESC_FAILURE, null);
    }
}
