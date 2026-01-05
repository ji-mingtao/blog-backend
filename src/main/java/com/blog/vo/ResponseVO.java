package com.blog.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 统一响应结构视图对象
 *
 * @author blog
 * @since 2024-05-04
 */
@AllArgsConstructor
@Builder
@Data
@Schema(description = "统一响应结构视图对象")
public class ResponseVO<T> {

    @Schema(description = "状态码", example = "200")
    private Integer code;

    @Schema(description = "响应消息", example = "操作成功")
    private String message;

    @Schema(description = "时间戳")
    private LocalDateTime timestamp;

    @Schema(description = "响应数据")
    private T data;

    /**
     * 构造成功响应
     */
    public ResponseVO() {
        this.code = 200;
        this.message = "操作成功";
        this.timestamp = LocalDateTime.now();
    }

    /**
     * 构造成功响应
     */
    public ResponseVO(T data) {
        this();
        this.data = data;
    }

    /**
     * 构造自定义响应
     */
    public ResponseVO(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
        this.timestamp = LocalDateTime.now();
    }

    /**
     * 构造自定义响应
     */
    public ResponseVO(Integer code, String message) {
        this(code, message, null);
    }

    /**
     * 成功响应静态方法
     */
    public static <T> ResponseVO<T> ok() {
        return new ResponseVO<>();
    }

    /**
     * 成功响应静态方法（带数据）
     */
    public static <T> ResponseVO<T> ok(T data) {
        return new ResponseVO<>(data);
    }

    /**
     * 成功响应静态方法（带数据和消息）
     */
    public static <T> ResponseVO<T> ok(T data, String message) {
        return new ResponseVO<>(200, message, data);
    }

    /**
     * 成功响应静态方法（只带消息）
     */
    public static <T> ResponseVO<T> ok(String message) {
        return new ResponseVO<>(200, message, null);
    }

    /**
     * 失败响应静态方法
     */
    public static <T> ResponseVO<T> fail(String message) {
        return new ResponseVO<>(500, message);
    }

    /**
     * 失败响应静态方法（带状态码）
     */
    public static <T> ResponseVO<T> fail(Integer code, String message) {
        return new ResponseVO<>(code, message);
    }

    /**
     * 失败响应静态方法（带状态码和数据）
     */
    public static <T> ResponseVO<T> fail(Integer code, String message, T data) {
        return new ResponseVO<>(code, message, data);
    }
}