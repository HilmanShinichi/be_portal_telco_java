package com.example.telcoportal.exception;

import com.example.telcoportal.entity.data.ErrorCode;
public class PortalException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    private final ErrorCode code;
    public PortalException(ErrorCode code) { super(code.getMessage()); this.code = code; }
    public ErrorCode getCode() { return code; }
}
