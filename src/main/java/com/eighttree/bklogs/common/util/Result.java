package com.eighttree.bklogs.common.util;

import com.eighttree.bklogs.common.constant.CommonConst;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

/**
 * 接口返回对象
 *
 * @author Eighttree
 * @since 2023年1月4日16:25:40
 */
@Data
public class Result<T> {
    private boolean success;
    private String message;
    public static final String MESSAGE_SUCCESS = "操作成功！";
    public static final String MESSAGE_FAIL = "操作失败！";
    private Integer code = 0;

    @JsonFormat(
            locale = "zh",
            timezone = "GMT+8",
            pattern = "yyyy-MM-dd HH:mm:ss"
    )
    private T result;
    private long timestamp = System.currentTimeMillis();

    public Result() {
    }

    public Result<T> error500(String message) {
        this.message = message;
        this.code = CommonConst.SC_INTERNAL_SERVER_ERROR_500;
        this.success = false;
        return this;
    }

    public static <T> Result<T> success(String message) {
        Result<T> result = new Result();
        result.message = message;
        result.code = CommonConst.SC_OK_200;
        result.success = true;
        return result;
    }

    public static <T> Result<T> success(T data) {
        Result<T> result = new Result();
        result.message = "成功";
        result.code = CommonConst.SC_OK_200;
        result.success = true;
        return result;
    }

    public static Result<Object> ok() {
        Result<Object> result = new Result();
        result.setSuccess(true);
        result.setCode(CommonConst.SC_OK_200);
        result.setMessage("成功");
        return result;
    }

    public static Result<Object> ok(String msg) {
        Result<Object> result = new Result();
        result.setSuccess(true);
        result.setCode(CommonConst.SC_OK_200);
        result.setMessage(msg);
        return result;
    }

    public static Result<Object> ok(Object data) {
        Result<Object> result = new Result();
        result.setSuccess(true);
        result.setCode(CommonConst.SC_OK_200);
        result.setResult(data);
        return result;
    }

    public static Result<Object> error(Object data) {
        Result<Object> result = new Result();
        result.setSuccess(true);
        result.setCode(CommonConst.SC_INTERNAL_SERVER_ERROR_500);
        result.setResult(data);
        return result;
    }

    public static Result<Object> ok(String message, Object data) {
        Result<Object> result = new Result();
        result.setSuccess(true);
        result.setCode(CommonConst.SC_OK_200);
        result.setMessage(message);
        result.setResult(data);
        return result;
    }

    public static <T> Result<T> error(String msg) {
        return error(CommonConst.SC_INTERNAL_SERVER_ERROR_500, msg);
    }

    public static <T> Result<T> error(int code, String msg) {
        Result<T> result = new Result();
        result.setCode(code);
        result.setMessage(msg);
        result.setSuccess(false);
        return result;
    }

    public static Result<Object> noauth(String msg) {
        return error(CommonConst.SC_JEECG_NO_AUTHZ, msg);
    }

    public boolean isSuccess() {
        return this.success;
    }
}
