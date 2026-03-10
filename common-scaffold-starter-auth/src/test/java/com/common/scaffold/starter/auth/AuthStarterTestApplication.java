package com.common.scaffold.starter.auth;

import com.common.scaffold.common.exception.CommonException;
import com.common.scaffold.common.exception.ErrorCodeEnum;
import com.common.scaffold.common.response.BaseResponse;
import com.common.scaffold.core.auth.PermissionProvider;
import com.common.scaffold.core.auth.annotation.AccessRateLimit;
import com.common.scaffold.core.auth.annotation.RequireLogin;
import com.common.scaffold.core.auth.annotation.RequirePerm;
import com.common.scaffold.core.auth.annotation.RequireRole;
import com.common.scaffold.starter.auth.config.AuthProperties;
import com.common.scaffold.starter.auth.security.AuthTokenService;
import com.common.scaffold.starter.auth.security.LoginFailLimitService;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@SpringBootConfiguration
@EnableAutoConfiguration
public class AuthStarterTestApplication {

    @Bean
    public PermissionProvider testPermissionProvider() {
        return new PermissionProvider() {
            @Override
            public List<String> loadRoles(String userId) {
                if ("admin".equals(userId)) {
                    return Collections.singletonList("ADMIN");
                }
                return Collections.singletonList("USER");
            }

            @Override
            public List<String> loadPermissions(String userId) {
                if ("admin".equals(userId)) {
                    return Arrays.asList("sys:read", "sys:write");
                }
                return Collections.singletonList("sys:read");
            }
        };
    }

    @RestController
    @RequestMapping("/auth")
    public static class TestAuthController {

        private final AuthTokenService authTokenService;
        private final LoginFailLimitService loginFailLimitService;
        private final AuthProperties authProperties;

        public TestAuthController(AuthTokenService authTokenService,
                                  LoginFailLimitService loginFailLimitService,
                                  AuthProperties authProperties) {
            this.authTokenService = authTokenService;
            this.loginFailLimitService = loginFailLimitService;
            this.authProperties = authProperties;
        }

        @PostMapping("/login/{id}")
        public BaseResponse login(@PathVariable("id") String id, HttpServletResponse response) {
            loginFailLimitService.checkLoginAllowed(id);
            if ("blocked-user".equals(id)) {
                loginFailLimitService.recordLoginFailure(id);
                throw new CommonException(ErrorCodeEnum.UNAUTHORIZED);
            }
            loginFailLimitService.recordLoginSuccess(id);
            String token = UUID.randomUUID().toString().replace("-", "");
            authTokenService.storeToken(token, id, authProperties.getDefaultTimeoutSeconds());
            Cookie cookie = new Cookie(authProperties.getTokenName(), token);
            cookie.setHttpOnly(true);
            cookie.setPath("/");
            response.addCookie(cookie);
            return BaseResponse.success();
        }

        @PostMapping("/logout")
        public BaseResponse logout(HttpServletRequest request, HttpServletResponse response) {
            String cookieToken = null;
            Cookie[] cookies = request.getCookies();
            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    if (cookie != null && authProperties.getTokenName().equals(cookie.getName())) {
                        cookieToken = cookie.getValue();
                        break;
                    }
                }
            }
            String token = authTokenService.resolveToken(request.getHeader(authProperties.getTokenHeader()), cookieToken);
            authTokenService.deleteToken(token);

            Cookie cookie = new Cookie(authProperties.getTokenName(), "");
            cookie.setHttpOnly(true);
            cookie.setPath("/");
            cookie.setMaxAge(0);
            response.addCookie(cookie);
            return BaseResponse.success();
        }

        @RequireLogin
        @GetMapping("/require-login")
        public BaseResponse requireLogin() {
            return BaseResponse.success();
        }

        @RequireRole("ADMIN")
        @GetMapping("/require-role")
        public BaseResponse requireRole() {
            return BaseResponse.success();
        }

        @RequirePerm("sys:write")
        @GetMapping("/require-perm")
        public BaseResponse requirePerm() {
            return BaseResponse.success();
        }

        @AccessRateLimit(limit = 2, windowSeconds = 60)
        @GetMapping("/rate-limit")
        public BaseResponse rateLimit() {
            return BaseResponse.success();
        }

        @GetMapping("/ctx")
        public String ctxUser() {
            com.common.scaffold.core.context.LoginUserContext context =
                    com.common.scaffold.core.context.LoginUserContextHolder.get();
            return context == null ? "NONE" : context.getUserId();
        }
    }
}
