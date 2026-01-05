package com.blog.exception;

import lombok.Getter;
import lombok.Setter;

/**
 * 业务异常类
 *
 * @author blog
 * @since 2024-05-04
 */
@Setter
public class BusinessException extends RuntimeException {

    @Getter
    private Integer code;
    private String message;

    public BusinessException(String message) {
        super(message);
        this.code = 500;
        this.message = message;
    }

    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }

}