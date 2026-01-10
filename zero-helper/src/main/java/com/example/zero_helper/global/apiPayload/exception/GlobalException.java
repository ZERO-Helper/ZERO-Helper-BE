package com.example.zero_helper.global.apiPayload.exception;

import com.example.zero_helper.global.apiPayload.code.ErrorCode;
import com.example.zero_helper.global.apiPayload.dto.ErrorResponseDTO;

public class GlobalException extends RuntimeException {
    private ErrorCode code;

    public GlobalException(ErrorCode code) {
        this.code = code;
    }

    public ErrorResponseDTO getErrorReasonHttpStatus() {
        return this.code.getReasonHttpStatus();
    }
}
