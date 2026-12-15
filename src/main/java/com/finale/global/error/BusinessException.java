package com.finale.global.error;

import lombok.Getter;

import java.util.List;
import java.util.Map;

@Getter
public class BusinessException extends RuntimeException {

    private final ErrorCode errorCode;
    private final List<ErrorResponse.FieldError> fieldErrors;
    private final Map<String, Object> details;

    // 기본 메시지를 그대로 쓸 때
    public BusinessException(ErrorCode errorCode) {
        this(errorCode, errorCode.getMessage(), null, null);
    }

    // 상황에 맞는 메시지로 바꾸고 싶을 때
    public BusinessException(ErrorCode errorCode, String message) {
        this(errorCode, message, null, null);
    }

    public BusinessException(ErrorCode errorCode, String message,
                             List<ErrorResponse.FieldError> fieldErrors,
                             Map<String, Object> details) {
        super(message);
        this.errorCode = errorCode;
        this.fieldErrors = fieldErrors;
        this.details = details;
    }
}
