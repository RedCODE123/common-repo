package com.common.scaffold.starter.auth.interceptor;

import com.common.scaffold.core.auth.annotation.MatchMode;
import com.common.scaffold.core.auth.annotation.RequireLogin;
import com.common.scaffold.core.auth.annotation.RequirePerm;
import com.common.scaffold.core.auth.annotation.RequireRole;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.lang.reflect.Method;
import java.util.Collection;

public class AuthAnnotationInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }
        HandlerMethod handlerMethod = (HandlerMethod) handler;
        Method method = handlerMethod.getMethod();
        Class<?> beanType = handlerMethod.getBeanType();

        if (hasRequireLogin(method, beanType)) {
            requireLogin();
        }

        RequireRole requireRole = findMergedAnnotation(method, beanType, RequireRole.class);
        if (requireRole != null) {
            requireLogin();
            checkRoles(requireRole);
        }

        RequirePerm requirePerm = findMergedAnnotation(method, beanType, RequirePerm.class);
        if (requirePerm != null) {
            requireLogin();
            checkPerms(requirePerm);
        }
        return true;
    }

    private void requireLogin() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!isAuthenticated(authentication)) {
            throw new InsufficientAuthenticationException("Unauthenticated");
        }
    }

    private boolean hasRequireLogin(Method method, Class<?> beanType) {
        return AnnotatedElementUtils.findMergedAnnotation(method, RequireLogin.class) != null
                || AnnotatedElementUtils.findMergedAnnotation(beanType, RequireLogin.class) != null;
    }

    private <T extends java.lang.annotation.Annotation> T findMergedAnnotation(Method method, Class<?> beanType, Class<T> type) {
        T methodAnn = AnnotatedElementUtils.findMergedAnnotation(method, type);
        if (methodAnn != null) {
            return methodAnn;
        }
        return AnnotatedElementUtils.findMergedAnnotation(beanType, type);
    }

    private void checkRoles(RequireRole requireRole) {
        String[] roles = requireRole.value();
        if (roles == null || roles.length == 0) {
            return;
        }
        Collection<? extends GrantedAuthority> authorities = currentAuthorities();
        if (requireRole.mode() == MatchMode.ANY) {
            for (String role : roles) {
                if (hasAuthority(authorities, "ROLE_" + role)) {
                    return;
                }
            }
            throw new AccessDeniedException("Forbidden role");
        }
        for (String role : roles) {
            if (!hasAuthority(authorities, "ROLE_" + role)) {
                throw new AccessDeniedException("Forbidden role");
            }
        }
    }

    private void checkPerms(RequirePerm requirePerm) {
        String[] perms = requirePerm.value();
        if (perms == null || perms.length == 0) {
            return;
        }
        Collection<? extends GrantedAuthority> authorities = currentAuthorities();
        if (requirePerm.mode() == MatchMode.ANY) {
            for (String perm : perms) {
                if (hasAuthority(authorities, perm) || hasAuthority(authorities, "PERM_" + perm)) {
                    return;
                }
            }
            throw new AccessDeniedException("Forbidden permission");
        }
        for (String perm : perms) {
            if (!hasAuthority(authorities, perm) && !hasAuthority(authorities, "PERM_" + perm)) {
                throw new AccessDeniedException("Forbidden permission");
            }
        }
    }

    private Collection<? extends GrantedAuthority> currentAuthorities() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!isAuthenticated(authentication)) {
            throw new InsufficientAuthenticationException("Unauthenticated");
        }
        return authentication.getAuthorities();
    }

    private boolean isAuthenticated(Authentication authentication) {
        return authentication != null
                && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken);
    }

    private boolean hasAuthority(Collection<? extends GrantedAuthority> authorities, String expected) {
        for (GrantedAuthority authority : authorities) {
            if (expected.equals(authority.getAuthority())) {
                return true;
            }
        }
        return false;
    }
}
