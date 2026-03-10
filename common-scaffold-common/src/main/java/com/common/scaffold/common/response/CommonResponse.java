package com.common.scaffold.common.response;

public class CommonResponse<T> extends BaseResponse {
    private static final long serialVersionUID = 1L;

    private T data;

    public static <T> CommonResponse<T> success(T data) {
        CommonResponse<T> response = new CommonResponse<>();
        response.setSuccess(true);
        response.setData(data);
        return response;
    }

    public static <T> CommonResponse<T> failedResponse(String code, String message) {
        CommonResponse<T> response = new CommonResponse<>();
        response.setSuccess(false);
        response.setErrorCode(code);
        response.setErrorMessage(message);
        return response;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
