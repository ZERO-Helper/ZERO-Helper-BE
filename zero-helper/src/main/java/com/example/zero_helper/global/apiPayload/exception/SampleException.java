package com.example.zero_helper.global.apiPayload.exception;

import com.example.zero_helper.global.apiPayload.code.ErrorCode;

public class SampleException extends GlobalException{
    public SampleException(ErrorCode code) {
        super(code);
    }
}
