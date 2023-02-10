package com.eighttree.bklogs.common.result;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;

/**
 * 接口返回对象
 *
 * @author Eighttree
 * @since 2023年1月4日16:25:40
 */
@Data
public class Result<T> {
    /**
     * 操作标识 true-成功 false-失败
     */
    private boolean success;
    /**
     * 描述
     */
    private String message;
    /**
     * 状态码
     */
    private Integer code;
    /**
     * 返回数据
     */
    private T data;
    /**
     * 发生时间
     */
    @JsonSerialize(using = ToStringSerializer.class)
    private long timestamp;

    public Result(boolean success, String message, Integer code, T data) {
        this.success = success;
        this.message = message;
        this.code = code;
        this.data = data;
        this.timestamp = System.currentTimeMillis();
    }

    public static <T> Result<T> success(String message) {
        return new Result<>(true, message, ResultCode.SUCCESS.getCode(), null);
    }

    public static <T> Result<T> success() {
        return new Result<>(true, ResultCode.SUCCESS.getMessage(), ResultCode.SUCCESS.getCode(), null);
    }

    public static <T> Result<T> success(T data) {
        return new Result<>(true, ResultCode.SUCCESS.getMessage(), ResultCode.SUCCESS.getCode(), data);
    }

    public static <T> Result<T> success(String message, T data) {
        return new Result<>(true, message, ResultCode.SUCCESS.getCode(), data);
    }

    public static <T> Result<T> success(Integer code, String message, T data) {
        return new Result<>(true, message, code, data);
    }

    public static <T> Result<T> success(Integer code, String message) {
        return new Result<>(true, message, code, null);
    }

    public static <T> Result<T> failed(String message) {
        return new Result<>(false, message, ResultCode.FAILED.getCode(), null);
    }

    public static <T> Result<T> failed() {
        return new Result<>(false, ResultCode.FAILED.getMessage(), ResultCode.FAILED.getCode(), null);
    }

    public static <T> Result<T> failed(T data) {
        return new Result<>(false, ResultCode.FAILED.getMessage(), ResultCode.FAILED.getCode(), data);
    }

    public static <T> Result<T> failed(String message, T data) {
        return new Result<>(false, message, ResultCode.FAILED.getCode(), data);
    }

    public static <T> Result<T> failed(Integer code, String message, T data) {
        return new Result<>(false, message, code, data);
    }

    public static <T> Result<T> failed(Integer code, String message) {
        return new Result<>(false, message, code, null);
    }
}
