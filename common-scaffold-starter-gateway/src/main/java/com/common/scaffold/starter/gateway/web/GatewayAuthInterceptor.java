package com.common.scaffold.starter.gateway.web;

import com.common.scaffold.starter.gateway.config.GatewayProperties;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.HandlerInterceptor;

public class GatewayAuthInterceptor implements HandlerInterceptor {

    private final GatewayProperties gatewayProperties;

    public GatewayAuthInterceptor(GatewayProperties gatewayProperties) {
        this.gatewayProperties = gatewayProperties;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader(gatewayProperties.getAuthHeader());
        if (gatewayProperties.getRequiredToken().equals(token)) {
            return true;
        }
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        return false;
    }
}
