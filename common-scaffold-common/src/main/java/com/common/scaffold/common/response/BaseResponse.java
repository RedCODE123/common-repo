package com.common.scaffold.common.response;

import java.io.Serializable;

public class BaseResponse implements Serializable {
    private static final long serialVersionUID = 1L;

    protected boolean success = true;
    protected String errorCode;
    protected String errorMessage;
    protected String requestId;
    protected String traceId;
    protected boolean businessException;

    public static BaseResponse success() {
        BaseResponse response = new BaseResponse();
        response.setSuccess(true);
        return response;
    }

    public static BaseResponse failed(String code, String message) {
        BaseResponse response = new BaseResponse();
        response.setSuccess(false);
        response.setErrorCode(code);
        response.setErrorMessage(message);
        return response;
    }

    public static BaseResponse failed(String code, String message, boolean businessException) {
        BaseResponse response = failed(code, message);
        response.setBusinessException(businessException);
        return response;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getTraceId() {
        return traceId;
    }

    public void setTraceId(String traceId) {
        this.traceId = traceId;
    }

    public boolean isBusinessException() {
        return businessException;
    }

    public void setBusinessException(boolean businessException) {
        this.businessException = businessException;
    }
}
