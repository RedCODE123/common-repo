package com.common.scaffold.starter.auth.interceptor;

import com.common.scaffold.core.context.LoginUserContext;
import com.common.scaffold.core.context.LoginUserContextHolder;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

public class LoginUserContextInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!isAuthenticated(authentication)) {
            return true;
        }
        String userId = String.valueOf(authentication.getPrincipal());
        LoginUserContext context = new LoginUserContext();
        context.setUserId(userId);
        context.setUsername(userId);

        List<String> roles = new ArrayList<>();
        List<String> permissions = new ArrayList<>();
        for (GrantedAuthority authority : authentication.getAuthorities()) {
            String value = authority.getAuthority();
            if (value == null) {
                continue;
            }
            if (value.startsWith("ROLE_")) {
                roles.add(value.substring("ROLE_".length()));
            } else if (value.startsWith("PERM_")) {
                permissions.add(value.substring("PERM_".length()));
            }
        }

        context.setRoles(roles);
        context.setPermissions(permissions);
        LoginUserContextHolder.set(context);
        return true;
    }

    private boolean isAuthenticated(Authentication authentication) {
        return authentication != null
                && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken);
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        LoginUserContextHolder.clear();
    }
}
