package com.eighttree.bklogs.common.result;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 接口返回对象
 *
 * @author Eighttree
 * @since 2023年1月4日16:25:40
 */
@Data
@ApiModel(value = "通用返回")
public class Result<T> {
    /**
     * 操作标识 true-成功 false-失败
     */
    @ApiModelProperty(value = "标识", dataType = "String")
    private boolean success;
    /**
     * 描述
     */
    @ApiModelProperty(value = "描述", dataType = "String")
    private String message;
    /**
     * 状态码
     */
    @ApiModelProperty(value = "状态码 200-请求成功", dataType = "Number")
    private Integer code;
    /**
     * 返回数据
     */
    @ApiModelProperty(value = "返回数据", dataType = "Object", allowEmptyValue = true)
    private T data;
    /**
     * 发生时间
     */
    @ApiModelProperty(value = "发生时间", dataType = "String")
    @JsonSerialize(using = ToStringSerializer.class)
    private long timestamp;

    public Result(boolean success, String message, Integer code, T data) {
        this.success = success;
        this.message = message;
        this.code = code;
        this.data = data;
        this.timestamp = System.currentTimeMillis();
    }

    public static <T> Result<T> ok(String message) {
        return new Result<>(true, message, ResultCode.SUCCESS.getCode(), null);
    }

    public static Result<String> ok() {
        return new Result<>(true, ResultCode.SUCCESS.getMessage(), ResultCode.SUCCESS.getCode(), null);
    }

    public static <T> Result<T> ok(T data) {
        return new Result<>(true, ResultCode.SUCCESS.getMessage(), ResultCode.SUCCESS.getCode(), data);
    }

    public static <T> Result<T> ok(String message, T data) {
        return new Result<>(true, message, ResultCode.SUCCESS.getCode(), data);
    }

    public static <T> Result<T> ok(Integer code, String message, T data) {
        return new Result<>(true, message, code, data);
    }

    public static <T> Result<T> ok(Integer code, String message) {
        return new Result<>(true, message, code, null);
    }

    public static <T> Result<T> error(String message) {
        return new Result<>(false, message, ResultCode.FAILED.getCode(), null);
    }

    public static <T> Result<T> error() {
        return new Result<>(false, ResultCode.FAILED.getMessage(), ResultCode.FAILED.getCode(), null);
    }

    public static <T> Result<T> error(T data) {
        return new Result<>(false, ResultCode.FAILED.getMessage(), ResultCode.FAILED.getCode(), data);
    }

    public static <T> Result<T> error(String message, T data) {
        return new Result<>(false, message, ResultCode.FAILED.getCode(), data);
    }

    public static <T> Result<T> error(Integer code, String message, T data) {
        return new Result<>(false, message, code, data);
    }

    public static <T> Result<T> error(Integer code, String message) {
        return new Result<>(false, message, code, null);
    }
}
