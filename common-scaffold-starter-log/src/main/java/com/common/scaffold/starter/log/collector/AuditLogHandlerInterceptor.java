package com.common.scaffold.starter.log.collector;

import com.common.scaffold.core.context.LoginUserContext;
import com.common.scaffold.core.context.LoginUserContextHolder;
import com.common.scaffold.starter.log.config.AuditLogProperties;
import com.common.scaffold.starter.log.model.AuditLogRecord;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Map;

public class AuditLogHandlerInterceptor implements HandlerInterceptor {

    private final AuditLogCollector auditLogCollector;
    private final AuditLogProperties auditLogProperties;

    public AuditLogHandlerInterceptor(AuditLogCollector auditLogCollector,
                                      AuditLogProperties auditLogProperties) {
        this.auditLogCollector = auditLogCollector;
        this.auditLogProperties = auditLogProperties;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        request.setAttribute("common.audit.startMs", System.currentTimeMillis());
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler,
                                Exception ex) {
        Long startMs = (Long) request.getAttribute("common.audit.startMs");
        long costMs = startMs == null ? 0L : Math.max(0L, System.currentTimeMillis() - startMs);

        AuditLogRecord record = new AuditLogRecord();
        record.setMethod(request.getMethod());
        record.setUri(request.getRequestURI());
        record.setStatus(response.getStatus());
        record.setSuccess(response.getStatus() < 400 && ex == null);
        record.setCostMs(costMs);
        record.setUserId(resolveUserId(request));
        record.setParams(buildParams(request));
        auditLogCollector.collect(record);
    }

    private String resolveUserId(HttpServletRequest request) {
        LoginUserContext context = LoginUserContextHolder.get();
        if (context != null && context.getUserId() != null) {
            return context.getUserId();
        }
        return request.getHeader("X-User-Id");
    }

    private String buildParams(HttpServletRequest request) {
        Map<String, String[]> paramMap = request.getParameterMap();
        if (paramMap == null || paramMap.isEmpty()) {
            return "{}";
        }
        StringBuilder builder = new StringBuilder("{");
        boolean first = true;
        for (Map.Entry<String, String[]> entry : paramMap.entrySet()) {
            if (!first) {
                builder.append(',');
            }
            first = false;
            builder.append('"').append(entry.getKey()).append('"').append(':');
            builder.append('"').append(resolveParamValue(entry.getKey(), entry.getValue())).append('"');
        }
        builder.append('}');
        return builder.toString();
    }

    private String resolveParamValue(String key, String[] values) {
        String value = values == null || values.length == 0 ? "" : values[0];
        if (!auditLogProperties.isMaskSensitive()) {
            return value;
        }
        String keyLower = key == null ? "" : key.toLowerCase();
        if (keyLower.contains("password") || keyLower.contains("pwd") || keyLower.contains("token") || keyLower.contains("secret")) {
            return "***";
        }
        return value;
    }
}
