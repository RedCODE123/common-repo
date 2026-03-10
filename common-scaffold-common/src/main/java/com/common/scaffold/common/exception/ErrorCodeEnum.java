package com.common.scaffold.common.exception;

public enum ErrorCodeEnum {
    PARAM_ERROR("PARAM_ERROR", "参数错误"),
    UNAUTHORIZED("UNAUTHORIZED", "未登录或登录已过期"),
    FORBIDDEN("FORBIDDEN", "权限不足"),
    TOO_MANY_REQUESTS("TOO_MANY_REQUESTS", "请求过于频繁"),
    LOGIN_BLOCKED("LOGIN_BLOCKED", "登录失败次数过多，请稍后重试"),
    BIZ_ERROR("BIZ_ERROR", "业务异常"),
    SYSTEM_ERROR("SYSTEM_ERROR", "系统异常");

    private final String code;
    private final String message;

    ErrorCodeEnum(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
