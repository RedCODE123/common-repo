package com.common.scaffold.starter.web;

import com.common.scaffold.common.exception.CommonException;
import com.common.scaffold.common.exception.ErrorCodeEnum;
import com.common.scaffold.common.response.BaseResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CommonException.class)
    @ResponseStatus(HttpStatus.OK)
    public BaseResponse handleCommonException(CommonException e) {
        return BaseResponse.failed(e.getErrorCode(), e.getErrorMessage(), true);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.OK)
    public BaseResponse handleIllegalArgumentException(IllegalArgumentException e) {
        return BaseResponse.failed(ErrorCodeEnum.PARAM_ERROR.getCode(), e.getMessage(), true);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public BaseResponse handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().hasErrors()
                ? e.getBindingResult().getAllErrors().get(0).getDefaultMessage()
                : ErrorCodeEnum.PARAM_ERROR.getMessage();
        return BaseResponse.failed(ErrorCodeEnum.PARAM_ERROR.getCode(), message, true);
    }

    @ExceptionHandler(InsufficientAuthenticationException.class)
    @ResponseStatus(HttpStatus.OK)
    public BaseResponse handleNotLoginException(InsufficientAuthenticationException e) {
        return BaseResponse.failed(ErrorCodeEnum.UNAUTHORIZED.getCode(), ErrorCodeEnum.UNAUTHORIZED.getMessage(), true);
    }

    @ExceptionHandler(AccessDeniedException.class)
    @ResponseStatus(HttpStatus.OK)
    public BaseResponse handleAuthForbiddenException(AccessDeniedException e) {
        return BaseResponse.failed(ErrorCodeEnum.FORBIDDEN.getCode(), ErrorCodeEnum.FORBIDDEN.getMessage(), true);
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.OK)
    public BaseResponse handleException(Exception e) {
        return BaseResponse.failed(ErrorCodeEnum.SYSTEM_ERROR.getCode(), ErrorCodeEnum.SYSTEM_ERROR.getMessage());
    }
}
