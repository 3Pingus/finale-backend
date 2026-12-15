package com.finale.global.error;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
        String code,
        String message,
        List<FieldError> fieldErrors,
        Map<String, Object> details,
        String traceId
) {

    public record FieldError(String field, String reason, String message) {}

    public static ErrorResponse of(ErrorCode errorCode, String message,
                                   List<FieldError> fieldErrors, Map<String, Object> details) {
        return new ErrorResponse(errorCode.name(), message,
                // 빈 목록이면 응답에서 제외
                (fieldErrors == null || fieldErrors.isEmpty()) ? null : fieldErrors,
                // 비어 있으면 응답에서 제외
                (details == null || details.isEmpty()) ? null : details,
                null // traceId: 생성 방식 결정 후 채움
        );
    }

    public static ErrorResponse of(ErrorCode errorCode) {
        return of(errorCode, errorCode.getMessage(), null, null);
    }
}